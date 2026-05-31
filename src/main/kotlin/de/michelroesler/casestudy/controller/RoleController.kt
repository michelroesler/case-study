package de.michelroesler.casestudy.controller


import de.michelroesler.casestudy.RoleDto
import de.michelroesler.casestudy.service.MigrationService
import de.michelroesler.casestudy.service.RoleService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/roles")
class RoleController (
    private val roleService: RoleService,
    private val migrationService: MigrationService
){

    @GetMapping()
    fun getRoles(): List<RoleDto>{
        return roleService.getAllRoles()
    }

    @GetMapping("/user/{id}")
    fun getRoleByUserId(@PathVariable("id", required = true) query: String?
    ): RoleDto?{
        return roleService.getRoleByUserId(query?.toLong() ?: 0)
    }

    @GetMapping("/{role}")
    fun getUserIdsByRole(@PathVariable("role", required = true) role: String?
    ): List<RoleDto> {
        return roleService.getUserIdsByRole(role.toString())
    }
}