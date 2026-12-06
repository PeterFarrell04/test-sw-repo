package sw_example.test_sw_repo.services

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.ArgumentMatchers.any
import org.mockito.Mockito.mock
import org.mockito.Mockito.never
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import org.springframework.http.HttpStatus
import org.springframework.web.server.ResponseStatusException
import sw_example.test_sw_repo.entities.User
import sw_example.test_sw_repo.repositories.UserRepository
import java.util.Optional
import java.util.UUID
import kotlin.test.assertEquals

class UserServiceTests {

	private val userRepository = mock(UserRepository::class.java)
	private val userService = UserService(userRepository)

	@Test
	fun createUserSavesUser() {
		val user = User(name = "Alice")
		val result = userService.createUser(user)
		assertEquals(user, result)
		verify(userRepository).save(user)
	}

	@Test
	fun getUserReturnsUser() {
		val user = User(name = "Alice")
		`when`(userRepository.findById(user.id)).thenReturn(Optional.of(user))
		assertEquals(user, userService.getUser(user.id))
	}

	@Test
	fun getUserThrowsWhenNotFound() {
		val id = UUID.randomUUID()
		`when`(userRepository.findById(id)).thenReturn(Optional.empty())
		val exception = assertThrows<ResponseStatusException> {
			userService.getUser(id)
		}
		assertEquals(HttpStatus.NOT_FOUND, exception.statusCode)
	}

	@Test
	fun updateUserChangesName() {
		val user = User(name = "Alice")
		val expected = User(id = user.id, name = "Bob")
		`when`(userRepository.findById(user.id)).thenReturn(Optional.of(user))
		`when`(userRepository.save(expected)).thenReturn(expected)
		val result = userService.updateUser(user.id, User(id = user.id, name = "Bob"))
		assertEquals("Bob", result.name)
		assertEquals(user.id, result.id)
		verify(userRepository).save(result)
	}

	@Test
	fun updateUserThrowsWhenNotFound() {
		val id = UUID.randomUUID()
		`when`(userRepository.findById(id)).thenReturn(Optional.empty())
		val exception = assertThrows<ResponseStatusException> {
			userService.updateUser(id, User(id = id, name = "Bob"))
		}
		assertEquals(HttpStatus.NOT_FOUND, exception.statusCode)
		verify(userRepository, never()).save(any(User::class.java))
	}

	@Test
	fun updateUserThrowsWhenIdChanged() {
		val id = UUID.randomUUID()
		val exception = assertThrows<ResponseStatusException> {
			userService.updateUser(id, User(id = UUID.randomUUID(), name = "Bob"))
		}
		assertEquals(HttpStatus.BAD_REQUEST, exception.statusCode)
		verify(userRepository, never()).save(any(User::class.java))
	}

	@Test
	fun deleteUserDeletes() {
		val id = UUID.randomUUID()
		`when`(userRepository.existsById(id)).thenReturn(true)
		userService.deleteUser(id)
		verify(userRepository).deleteById(id)
	}

	@Test
	fun deleteUserThrowsWhenNotFound() {
		val id = UUID.randomUUID()
		`when`(userRepository.existsById(id)).thenReturn(false)
		val exception = assertThrows<ResponseStatusException> {
			userService.deleteUser(id)
		}
		assertEquals(HttpStatus.NOT_FOUND, exception.statusCode)
		verify(userRepository, never()).deleteById(id)
	}
}