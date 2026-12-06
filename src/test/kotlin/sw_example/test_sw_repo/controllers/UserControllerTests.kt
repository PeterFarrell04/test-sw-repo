package sw_example.test_sw_repo.controllers

import org.junit.jupiter.api.Test
import org.mockito.Mockito.doThrow
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import org.springframework.test.web.servlet.setup.MockMvcBuilders
import org.springframework.web.server.ResponseStatusException
import sw_example.test_sw_repo.entities.User
import sw_example.test_sw_repo.services.UserService
import java.util.UUID

class UserControllerTests {

	private val userService = mock(UserService::class.java)
	private val mockMvc: MockMvc = MockMvcBuilders.standaloneSetup(UserController(userService)).build()

	@Test
	fun getUserReturnsOk() {
		val user = User(name = "Alice")
		`when`(userService.getUser(user.id)).thenReturn(user)
		mockMvc.perform(get("/api/users/${user.id}"))
			.andExpect(status().isOk)
			.andExpect(jsonPath("$.name").value("Alice"))
	}

	@Test
	fun getUserReturnsNotFound() {
		val id = UUID.randomUUID()
		`when`(userService.getUser(id)).thenThrow(ResponseStatusException(HttpStatus.NOT_FOUND))
		mockMvc.perform(get("/api/users/$id"))
			.andExpect(status().isNotFound)
	}

	@Test
	fun updateUserReturnsOk() {
		val id = UUID.randomUUID()
		val user = User(id = id, name = "Bob")
		`when`(userService.updateUser(id, user)).thenReturn(user)
		mockMvc.perform(
			put("/api/users/$id")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""{"id":"$id","name":"Bob"}""")
		)
			.andExpect(status().isOk)
			.andExpect(jsonPath("$.name").value("Bob"))
	}

	@Test
	fun updateUserReturnsNotFound() {
		val id = UUID.randomUUID()
		val user = User(id = id, name = "Bob")
		`when`(userService.updateUser(id, user)).thenThrow(ResponseStatusException(HttpStatus.NOT_FOUND))
		mockMvc.perform(
			put("/api/users/$id")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""{"id":"$id","name":"Bob"}""")
		)
			.andExpect(status().isNotFound)
	}

	@Test
	fun updateUserReturnsBadRequestWhenIdChanged() {
		val id = UUID.randomUUID()
		val user = User(id = UUID.randomUUID(), name = "Bob")
		`when`(userService.updateUser(id, user)).thenThrow(ResponseStatusException(HttpStatus.BAD_REQUEST))
		mockMvc.perform(
			put("/api/users/$id")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""{"id":"${user.id}","name":"Bob"}""")
		)
			.andExpect(status().isBadRequest)
	}

	@Test
	fun deleteUserReturnsOk() {
		val id = UUID.randomUUID()
		mockMvc.perform(delete("/api/users/$id"))
			.andExpect(status().isOk)
	}

	@Test
	fun deleteUserReturnsNotFound() {
		val id = UUID.randomUUID()
		doThrow(ResponseStatusException(HttpStatus.NOT_FOUND)).`when`(userService).deleteUser(id)
		mockMvc.perform(delete("/api/users/$id"))
			.andExpect(status().isNotFound)
	}
}