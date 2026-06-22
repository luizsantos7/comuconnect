package com.example.comuconnect.controller

import com.example.comuconnect.dto.mapper.toUserAccountResponse
import com.example.comuconnect.dto.useraccount.UserAccountRequest
import com.example.comuconnect.dto.useraccount.UserAccountResponse
import com.example.comuconnect.dto.userlogin.UserLoginRequest
import com.example.comuconnect.service.UserAccountService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/users")
class UserAccountController(
    private val userAccountService: UserAccountService
) {

    @GetMapping("/{email}")
    fun findByEmail(@PathVariable email: String): ResponseEntity<UserAccountResponse> {
        val user = userAccountService.findByEmail(email)
        return ResponseEntity.ok(user.toUserAccountResponse())
    }

    @GetMapping("/login")
    fun loginUser(@RequestBody user: UserLoginRequest) : UserAccountResponse {
        val userFound = userAccountService.authenticateUser(user.email, user.password)
        return userFound
    }

    @PostMapping
    fun createUser(@RequestBody userRequest: UserAccountRequest): ResponseEntity<UserAccountResponse> {
        val createdUser = userAccountService.createUser(userRequest)
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser)
    }

    @PutMapping
    fun updateUser(@RequestBody userRequest: UserAccountRequest): ResponseEntity<UserAccountResponse> {
        val updatedUser =
            userAccountService.updateUser(
                email = userRequest.email,
                user = userRequest,
            )
        return ResponseEntity.ok(updatedUser)
    }

    @DeleteMapping
    fun deleteUser(@RequestBody userRequest: UserAccountRequest): ResponseEntity<Void> {
        userAccountService.delete(userRequest.email)
        return ResponseEntity.noContent().build()
    }
}