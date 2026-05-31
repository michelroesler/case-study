package de.michelroesler.casestudy.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

@Entity
@Table(name = "user_roles")
class UserRole(

    @Id
    @Column(name = "user_id", nullable = false)
    val userId: Long,

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "user_role", columnDefinition = "text[]")
    val role: List<String>,
)
