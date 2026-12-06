package sw_example.test_sw_repo.services

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import org.springframework.web.server.ResponseStatusException
import sw_example.test_sw_repo.entities.User
import sw_example.test_sw_repo.repositories.UserRepository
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
		`when`(userRepository.findAll()).thenReturn(listOf(user))
		assertEquals(user, userService.getUser(user.id))
	}

	@Test
	fun getUserThrowsWhenNotFound() {
		`when`(userRepository.findAll()).thenReturn(listOf())
		assertThrows<ResponseStatusException> {
			userService.getUser(UUID.randomUUID())
		}
	}

	@Test
	fun updateUserChangesName() {
		val user = User(name = "Alice")
		`when`(userRepository.findAll()).thenReturn(listOf(user))
		val result = userService.updateUser(user.id, User(id = user.id, name = "Bob"))
		assertEquals("Bob", result.name)
		assertEquals(user.id, result.id)
	}

	@Test
	fun deleteUserDeletes() {
		val id = UUID.randomUUID()
		`when`(userRepository.existsById(id)).thenReturn(true)
		userService.deleteUser(id)
		verify(userRepository).deleteById(id)
	}
}
