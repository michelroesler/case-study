package de.michelroesler.casestudy.service

import de.michelroesler.casestudy.RoleDto
import de.michelroesler.casestudy.repository.RoleRepository
import org.springframework.stereotype.Service

@Service
class RoleService (
    val roleRepository: RoleRepository
){
    fun getAllRoles(): List<RoleDto>{
        return roleRepository
            .findAll()
            .map { it.toDto() }
    }

    fun getRoleByUserId(id: Long): RoleDto?{
        return roleRepository
            .findByUserId(id)
            ?.toDto()
    }

    fun getUserIdsByRole(role: String): List<RoleDto>{
        return roleRepository
            .findByRole(role)
            .map { it.toDto() }
    }
}