package com.example.comuconnect.service

import com.example.comuconnect.dto.mapper.toUserAccount
import com.example.comuconnect.dto.mapper.toUserAccountResponse
import com.example.comuconnect.dto.useraccount.UserAccountRequest
import com.example.comuconnect.dto.useraccount.UserAccountResponse
import com.example.comuconnect.exeception.ResourceNotFoundException
import com.example.comuconnect.exeception.ValidationException
import com.example.comuconnect.exeception.BusinessException
import com.example.comuconnect.model.UserAccount
import com.example.comuconnect.repository.UserAccountRepository
import org.springframework.stereotype.Service

@Service
class UserAccountService(private val repository: UserAccountRepository) {


    fun findByEmail(email: String): UserAccount {
        return repository.findByEmail(email)
            ?: throw ResourceNotFoundException("Usuário com email '$email' não encontrado")
    }

    fun authenticateUser(email : String, password : String) : UserAccountResponse{
        val userFound = repository.findByEmailAndPassword(email,password)
        when{
            userFound == null -> throw IllegalArgumentException("Usuario não encontrado!")
            else -> return userFound.toUserAccountResponse()
        }
    }

    fun createUser(user: UserAccountRequest): UserAccountResponse {
        validateNewUser(user)
        val userAcc = user.toUserAccount()
        val savedUser = repository.save(userAcc)
        return savedUser.toUserAccountResponse()
    }

    fun updateUser(email: String, user: UserAccountRequest): UserAccountResponse {
        val existingUser = repository.findByEmail(email)
            ?: throw ResourceNotFoundException("Usuário com email '$email' não encontrado")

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

        val savedUser = repository.save(updatedUser)
        return savedUser.toUserAccountResponse()
    }

    fun delete(email: String) {
        val user = repository.findByEmail(email)
            ?: throw ResourceNotFoundException("Usuário com email '$email' não encontrado")
        repository.delete(user)
    }

    private fun validateNewUser(user: UserAccountRequest) {
        if (user.email.isBlank()) {
            throw ValidationException("O email não pode estar em branco")
        }
        if (user.password.isBlank()) {
            throw ValidationException("A senha não pode estar em branco")
        }

        if (accountExists(user.email)) {
            throw BusinessException("Email '${user.email}' já cadastrado")
        }
    }

    private fun validateUpdateUser(user: UserAccountRequest, currentEmail: String) {
        if (user.email.isBlank()) {
            throw ValidationException("O email não pode estar em branco")
        }
        if (user.password.isBlank()) {
            throw ValidationException("A senha não pode estar em branco")
        }

        if (user.email != currentEmail && accountExists(user.email)) {
            throw BusinessException("Email '${user.email}' já cadastrado")
        }
    }

    private fun accountExists(email: String): Boolean =
        repository.existsByEmail(email)
}