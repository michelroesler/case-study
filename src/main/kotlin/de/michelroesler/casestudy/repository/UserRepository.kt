package de.michelroesler.casestudy.repository

import de.michelroesler.casestudy.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User, Long>{

    fun findByMail(mail: String): User?

    @Query("""
        SELECT q 
        FROM User q
        WHERE q.mail LIKE %:query% 
    """)
    fun findByCompanyName(query: String): List<User>

    @Query("""
        SELECT id 
        FROM User
    """)
    fun findAllIds(): List<Long>
}

