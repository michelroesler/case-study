package de.michelroesler.casestudy.service

import de.michelroesler.casestudy.UserDto
import de.michelroesler.casestudy.repository.UserRepository
import org.springframework.stereotype.Service
import java.util.Optional

@Service
class UserService (
    val userRepository: UserRepository
){

    fun getUsers(query: String?): List<UserDto> {
        return if(query != null){
            userRepository
                .findByCompanyName(query)
                .map { it.toDto() }
        } else {
            userRepository
                .findAll()
                .map { it.toDto() }
        }
    }

    fun getUserById(id: Long): Optional<UserDto?>? {
        return userRepository
            .findById(id)
            .map { it.toDto() }
    }

    fun getUserByMail(mail: String): UserDto?{
        return userRepository
            .findByMail(mail)
            ?.toDto()
    }
}