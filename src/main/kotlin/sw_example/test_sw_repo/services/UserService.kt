package sw_example.test_sw_repo.services

import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import sw_example.test_sw_repo.entities.User
import sw_example.test_sw_repo.repositories.UserRepository
import java.util.UUID

@Service
class UserService(
    val userRepository: UserRepository
) {

    fun createUser(user : User): User {
        userRepository.save(user)
        return user
    }

    fun deleteUser(id : UUID) {
        if (!userRepository.existsById(id)) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")
        }
        userRepository.deleteById(id)
    }

    fun getUser(id : UUID) : User {
        return userRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")
        }
    }

    fun updateUser(id : UUID, newUser : User) : User {
        if (newUser.id != id) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "User id cannot be changed")
        }
        val existingUser = getUser(id)
        val updatedUser = User(id = existingUser.id, name = newUser.name)
        return userRepository.save(updatedUser)
    }
}