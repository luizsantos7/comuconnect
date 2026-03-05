package com.example.comuconnect.repository

import com.example.comuconnect.model.UserAccount
import org.springframework.data.jpa.repository.JpaRepository

interface UserAccountRepository : JpaRepository<UserAccount, Long>{

    fun findByEmail(email: String): UserAccount?

    fun existsByEmail(email: String): Boolean

    fun findByPhoneNumber(phoneNumber: String): UserAccount?

    fun findByEmailAndPassword(email: String, password: String): UserAccount?
}