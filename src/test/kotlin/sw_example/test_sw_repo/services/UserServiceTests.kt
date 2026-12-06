package sw_example.test_sw_repo.services

import org.junit.jupiter.api.Test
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
import kotlin.test.assertFailsWith

class UserServiceTests {

    private val userRepository = mock(UserRepository::class.java)
    private val userService = UserService(userRepository)

    @Test
    fun createUserSavesAndReturnsUser() {
        val user = User(name = "Alice")
        val result = userService.createUser(user)
        assertEquals(user, result)
        verify(userRepository).save(user)
    }

    @Test
    fun getUserReturnsUserWhenFound() {
        val user = User(name = "Alice")
        `when`(userRepository.findById(user.id)).thenReturn(Optional.of(user))
        assertEquals(user, userService.getUser(user.id))
    }

    @Test
    fun getUserThrowsWhenNotFound() {
        val id = UUID.randomUUID()
        `when`(userRepository.findById(id)).thenReturn(Optional.empty())
        val ex = assertFailsWith<ResponseStatusException> { userService.getUser(id) }
        assertEquals(HttpStatus.NOT_FOUND, ex.statusCode)
    }

    @Test
    fun updateUserChangesName() {
        val user = User(name = "Alice")
        `when`(userRepository.findById(user.id)).thenReturn(Optional.of(user))
        val result = userService.updateUser(user.id, User(id = user.id, name = "Bob"))
        assertEquals("Bob", result.name)
        assertEquals(user.id, result.id)
    }

    @Test
    fun updateUserThrowsWhenNotFound() {
        val id = UUID.randomUUID()
        `when`(userRepository.findById(id)).thenReturn(Optional.empty())
        assertFailsWith<ResponseStatusException> { userService.updateUser(id, User(id = id, name = "Bob")) }
    }

    @Test
    fun updateUserThrowsBadRequestWhenIdChanged() {
        val id = UUID.randomUUID()
        val ex = assertFailsWith<ResponseStatusException> {
            userService.updateUser(id, User(id = UUID.randomUUID(), name = "Bob"))
        }
        assertEquals(HttpStatus.BAD_REQUEST, ex.statusCode)
        verify(userRepository, never()).save(any(User::class.java))
    }

    @Test
    fun deleteUserDeletesWhenFound() {
        val id = UUID.randomUUID()
        `when`(userRepository.existsById(id)).thenReturn(true)
        userService.deleteUser(id)
        verify(userRepository).deleteById(id)
    }

    @Test
    fun deleteUserThrowsNotFoundWhenMissing() {
        val id = UUID.randomUUID()
        `when`(userRepository.existsById(id)).thenReturn(false)
        val ex = assertFailsWith<ResponseStatusException> { userService.deleteUser(id) }
        assertEquals(HttpStatus.NOT_FOUND, ex.statusCode)
        verify(userRepository, never()).deleteById(id)
    }
}
