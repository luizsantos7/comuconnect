package com.example.comuconnect.controller

import com.example.comuconnect.dto.request.UserLoginRequest
import com.example.comuconnect.dto.response.UserAccountResponse
import com.example.comuconnect.model.UserAccount
import com.example.comuconnect.service.UserAuthService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
class AuthController(val userAuthService: UserAuthService) {

    @GetMapping("/login")
    fun loginUser(@RequestBody user: UserLoginRequest) : UserAccountResponse {
        val userFound = userAuthService.authenticateUser(user.email, user.password)
        return userFound
    }
}