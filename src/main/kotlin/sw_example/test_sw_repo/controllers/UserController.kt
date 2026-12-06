package sw_example.test_sw_repo.controllers

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import sw_example.test_sw_repo.entities.User
import sw_example.test_sw_repo.services.UserService
import java.util.UUID

@RestController()
@RequestMapping("/api/users")
class UserController(
    private val userService: UserService
) {

    @PostMapping()
    fun createUser(
        @RequestBody user : User
    ) : ResponseEntity<User> {
        val response = userService.createUser(user)
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    fun getUser(
        @PathVariable id : UUID
    ) : ResponseEntity<User> {
        val response = userService.getUser(id)
        return ResponseEntity.ok(response)
    }

    @PutMapping("/{id}")
    fun updateUser(
        @PathVariable id : UUID,
        @RequestBody newUser : User
    ) : ResponseEntity<User> {
        val response = userService.updateUser(id, newUser)
        return ResponseEntity.ok(response)
    }

    @DeleteMapping("/{id}")
    fun deleteUser(
        @PathVariable id : UUID
    ) : ResponseEntity<Unit> {
        val response = userService.deleteUser(id)
        return ResponseEntity.ok(response)
    }
}