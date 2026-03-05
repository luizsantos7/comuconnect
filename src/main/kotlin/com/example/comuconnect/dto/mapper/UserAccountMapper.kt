package com.example.comuconnect.dto.mapper

import com.example.comuconnect.dto.request.UserAccountRequest
import com.example.comuconnect.dto.response.UserAccountResponse
import com.example.comuconnect.model.UserAccount


fun UserAccountRequest.toUserAccount(): UserAccount {
    return UserAccount(
        name = this.name,
        nickname = this.nickname,
        email = this.email,
        password = this.password,
        phoneNumber = this.phoneNumber,
    )
}

fun UserAccount.toUserAccountResponse(): UserAccountResponse {
    return UserAccountResponse(
        id = this.id,
        name = this.name,
        nickname = this.nickname,
        email = this.email,
        phoneNumber = this.phoneNumber,
    )
}