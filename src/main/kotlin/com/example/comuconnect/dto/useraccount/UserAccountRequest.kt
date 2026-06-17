package com.example.comuconnect.dto.useraccount

data class UserAccountRequest(
    val name: String = "",
    val nickname: String = "",
    val email: String = "",
    val password: String = "",
    val phoneNumber: String = "",
)