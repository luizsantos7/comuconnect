package com.example.comuconnect.dto.response

data class UserAccountResponse(
    val id: Long = 0L,
    val name: String = "",
    val nickname: String = "",
    val email: String = "",
    val phoneNumber: String = "",
)