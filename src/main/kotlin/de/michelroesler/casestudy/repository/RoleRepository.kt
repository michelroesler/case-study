package de.michelroesler.casestudy.repository

import de.michelroesler.casestudy.entity.UserRole
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface RoleRepository : JpaRepository<UserRole, Long>{
     fun deleteByUserId(userId: Long)
     fun findByUserId(userId: Long): UserRole?
     fun findByRole(role: String): List<UserRole>
}