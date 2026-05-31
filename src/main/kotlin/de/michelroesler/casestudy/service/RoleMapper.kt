package de.michelroesler.casestudy.service

import de.michelroesler.casestudy.RoleDto
import de.michelroesler.casestudy.entity.UserRole


    fun UserRole.toDto(): RoleDto{
        return RoleDto(
            userId = this.userId,
            role = this.role
        )
    }

    fun RoleDto.toEntity(): UserRole{
        return UserRole(
            userId = this.userId,
            role = this.role,
        )
    }
