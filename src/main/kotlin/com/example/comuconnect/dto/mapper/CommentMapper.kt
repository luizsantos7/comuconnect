package com.example.comuconnect.dto.mapper

import com.example.comuconnect.dto.comment.CommentRequest
import com.example.comuconnect.dto.comment.CommentResponse
import com.example.comuconnect.model.CommentModel
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun CommentModel.toCommentResponse(): CommentResponse {
    return CommentResponse(
        id = this.id,
        body = this.body,
        isModified = this.isModified,
        createdDate = this.createdDate,
        likes = this.likes,
        userOwner = this.userOwner,
        fatherPost = this.fatherPost,
    )
}

@OptIn(ExperimentalUuidApi::class)
fun CommentRequest.toCommentModel(): CommentModel {
    return CommentModel(
        body = this.body,
        userOwner = this.userOwner,
        fatherPost = this.fatherPost,
    )
}