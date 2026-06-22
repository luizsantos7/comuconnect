package com.example.comuconnect.dto.comment

import com.example.comuconnect.model.PostModel
import com.example.comuconnect.model.UserAccount

data class CommentRequest(
    val body: String = "",
    val userOwner: UserAccount = UserAccount(),
    val fatherPost: PostModel = PostModel(),
)
