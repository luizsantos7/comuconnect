package com.example.comuconnect.dto.post


data class PostRequest(
    val title: String,
    val body: String,
    val content: String,
    val userOwnerId: Long
)