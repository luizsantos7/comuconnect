package com.example.comuconnect.service

import com.example.comuconnect.dto.mapper.toUserAccount
import com.example.comuconnect.dto.mapper.toUserAccountResponse
import com.example.comuconnect.dto.request.UserAccountRequest
import com.example.comuconnect.dto.response.UserAccountResponse
import com.example.comuconnect.model.UserAccount
import com.example.comuconnect.repository.UserAccountRepository
import org.springframework.stereotype.Service

@Service
class UserAccountService(private val repository: UserAccountRepository) {

    fun findByEmail(email: String): UserAccount? {
        return repository.findByEmail(email)
    }

    fun createUser(user: UserAccountRequest): UserAccountResponse {
        validateNewUser(user)
        val userAcc = user.toUserAccount()
        return repository.save(userAcc).toUserAccountResponse()
    }

    fun updateUser(email: String, user: UserAccountRequest): UserAccountResponse {
        val existingUser = repository.findByEmail(email)
            ?: throw IllegalStateException("Email não encontrado!")

        validateUpdateUser(user, email)

        val updatedUser = existingUser.copy(
            email = user.email,
            password = user.password,
            name = user.name,
            id = existingUser.id,
            nickname = user.nickname,
            phoneNumber = user.phoneNumber,
            active = existingUser.active,
        )

        return repository.save(updatedUser).toUserAccountResponse()
    }

    fun delete(email: String) {
        val user = repository.findByEmail(email)
            ?: throw IllegalStateException("Email não encontrado!")
        repository.delete(user)
    }

    private fun validateNewUser(user: UserAccountRequest) {
        require(user.email.isNotBlank()) { "O email não pode estar em branco" }
        require(user.password.isNotBlank()) { "A senha não pode estar em branco" }

        if (accountExists(user.email)) {
            throw IllegalStateException("Email já cadastrado!")
        }
    }

    private fun validateUpdateUser(user: UserAccountRequest, currentEmail: String) {
        require(user.email.isNotBlank()) { "O email não pode estar em branco" }
        require(user.password.isNotBlank()) { "A senha não pode estar em branco" }

        if (user.email != currentEmail && accountExists(user.email)) {
            throw IllegalStateException("Email já cadastrado!")
        }
    }

    private fun accountExists(email: String): Boolean =
        repository.existsByEmail(email)
}