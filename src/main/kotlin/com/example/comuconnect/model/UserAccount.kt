package com.example.comuconnect.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity(name = "UserAccount")
data class UserAccount (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id : Long = 0L,
    val name : String = "",
    val nickname : String = "",
    val email : String = "",
    val password : String = "",
    val phoneNumber : String = "",
    val active : Boolean = false,
)
