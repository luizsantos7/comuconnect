package com.example.comuconnect.dto.useraccount

data class UserAccountResponse(
    val id: Long = 0L,
    val name: String = "",
    val nickname: String = "",
    val email: String = "",
    val phoneNumber: String = "",
)