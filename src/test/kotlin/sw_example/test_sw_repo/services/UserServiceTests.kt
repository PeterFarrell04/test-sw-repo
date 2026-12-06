package sw_example.test_sw_repo.services

import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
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
        assertFailsWith<ResponseStatusException> { userService.getUser(id) }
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
    fun deleteUserCallsRepository() {
        val id = UUID.randomUUID()
        userService.deleteUser(id)
        verify(userRepository).deleteById(id)
    }
}