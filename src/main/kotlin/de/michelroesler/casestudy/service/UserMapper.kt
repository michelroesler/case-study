package de.michelroesler.casestudy.service

import de.michelroesler.casestudy.UserDto
import de.michelroesler.casestudy.entity.User


    fun User.toDto(): UserDto {
        return UserDto(
            id = this.id,
            mail = this.mail
        )
    }

    fun UserDto.toEntity(): User {
        return User(
            id = this.id,
            mail = this.mail
        )
    }