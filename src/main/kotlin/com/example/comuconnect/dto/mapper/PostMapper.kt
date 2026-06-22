package com.example.comuconnect.dto.mapper

import com.example.comuconnect.dto.post.PostRequest
import com.example.comuconnect.dto.post.PostResponse
import com.example.comuconnect.model.PostModel
import kotlin.uuid.ExperimentalUuidApi


@OptIn(ExperimentalUuidApi::class)
fun PostModel.toPostResponse(): PostResponse {
    return PostResponse(
        id = this.id,
        title = this.title,
        body = this.body,
        content = this.content,
        createdDate = this.createdDate,
        isModified = this.isModified,
        commentsCount = this.commentsCount,
        likes = this.likes,
        userOwnerName = this.userOwner.name,
        userOwnerNickname = this.userOwner.nickname,
        comments = this.comments.map { it.toCommentResponse()}
    )
}
