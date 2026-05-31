package de.michelroesler.casestudy.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "users")
class User(

    @Id
    @Column(name = "user_id", nullable = false)
    val id: Long,

    @Column(name = "mail", nullable = false, unique = true)
    val mail: String
)
