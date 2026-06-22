package com.example.comuconnect.dto.mapper

import com.example.comuconnect.dto.useraccount.UserAccountRequest
import com.example.comuconnect.dto.useraccount.UserAccountResponse
import com.example.comuconnect.model.UserAccount
import kotlin.uuid.ExperimentalUuidApi


@OptIn(ExperimentalUuidApi::class)
fun UserAccountRequest.toUserAccount(): UserAccount {
    return UserAccount(
        name = this.name,
        nickname = this.nickname,
        email = this.email,
        password = this.password,
        phoneNumber = this.phoneNumber,
    )
}

@OptIn(ExperimentalUuidApi::class)
fun UserAccount.toUserAccountResponse(): UserAccountResponse {
    return UserAccountResponse(
        id = this.id,
        name = this.name,
        nickname = this.nickname,
        email = this.email,
        phoneNumber = this.phoneNumber,
        posts = this.posts,
    )
}