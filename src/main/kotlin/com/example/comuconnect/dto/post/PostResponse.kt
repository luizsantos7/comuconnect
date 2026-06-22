package com.example.comuconnect.dto.post

data class PostResponse(
    val id: Long,
    val title: String,
    val body: String,
    val content: String,
    val createdDate: String,
    val isModified: Boolean,
    val commentsCount: Long,
    val likes: Long,
    val userOwnerName: String,
    val userOwnerNickname: String
)
