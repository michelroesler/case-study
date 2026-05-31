package de.michelroesler.casestudy.controller

import de.michelroesler.casestudy.UserDto
import de.michelroesler.casestudy.service.MigrationService
import de.michelroesler.casestudy.service.UserService

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.util.Optional

@RestController
@RequestMapping("/users")
class UserController(
    private val userService: UserService,
    private val migrationService: MigrationService
) {


    @GetMapping
    fun getUsersByQuery(@RequestParam("q", required = false) query: String?): List<UserDto>{
        return userService.getUsers(query)
    }

    @GetMapping("/{id}")
    fun getUserById(@PathVariable(value = "id", required = true) id: Long): Optional<UserDto?>? {
        return userService.getUserById(id)
    }

    @GetMapping("/mail")
    fun getUserByMail(mail: String): UserDto?{
        return userService.getUserByMail(mail)
    }
}