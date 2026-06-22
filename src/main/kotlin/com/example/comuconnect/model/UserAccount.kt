package com.example.comuconnect.model

import jakarta.persistence.CascadeType
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany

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
    val active : Boolean = true,
    @OneToMany(mappedBy = "userOwner", cascade = [CascadeType.ALL])
    val posts: List<PostModel> = emptyList()
)
