package com.example.comuconnect.dto.useraccount

import com.example.comuconnect.model.PostModel

data class UserAccountResponse(
    val id: Long = 0L,
    val name: String = "",
    val nickname: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val posts: List<PostModel> = listOf(),
)