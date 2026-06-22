package com.example.comuconnect.dto.comment

import com.example.comuconnect.model.PostModel
import com.example.comuconnect.model.UserAccount

data class CommentResponse(
    val id: Long = 0L,
    val body: String = "",
    val createdDate: String = "",
    val isModified: Boolean = false,
    val likes: Long = 0L,
    val userOwner: UserAccount,
    val fatherPost: PostModel
)
