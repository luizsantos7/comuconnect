package com.example.comuconnect.service

import com.example.comuconnect.dto.mapper.toUserAccount
import com.example.comuconnect.dto.mapper.toUserAccountResponse
import com.example.comuconnect.dto.request.UserAccountRequest
import com.example.comuconnect.dto.response.UserAccountResponse
import com.example.comuconnect.model.UserAccount
import com.example.comuconnect.repository.UserAccountRepository
import org.springframework.stereotype.Service

@Service
class UserAccountService(val repository: UserAccountRepository) {

    fun findByEmail(email: String): UserAccount? {
        return repository.findByEmail(email)
    }

    fun createUser(user: UserAccountRequest): UserAccountResponse {

        if (repository.existsByEmail(user.email)) {
            throw IllegalStateException("Email ja cadastrado!")
        }
        when {
            user.email.isBlank() -> throw IllegalArgumentException("O email não pode estar em branco")
            user.password.isBlank() -> throw IllegalArgumentException("A senha esta em branco")
        }
        val userAcc = user.toUserAccount()
        repository.save(userAcc)
        val userResponse = userAcc.toUserAccountResponse()

        return userResponse
    }

    fun updateUser(user: UserAccountRequest): UserAccountResponse {
        if (repository.existsByEmail(user.email)) {
            val userAcc = user.toUserAccount()
            repository.save(userAcc)
            val userResponse = userAcc.toUserAccountResponse()
            return userResponse
        }
        throw IllegalStateException("Email não encontrado!")
    }
    
    fun delete(user: UserAccountRequest){
        if (repository.existsByEmail(user.email)) {
            repository.delete(user.toUserAccount())
        }
        throw IllegalStateException("Email não encontrado!")
    }
}