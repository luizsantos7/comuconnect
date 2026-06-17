package com.example.comuconnect.service
import com.example.comuconnect.dto.mapper.toUserAccountResponse
import com.example.comuconnect.dto.useraccount.UserAccountResponse
import com.example.comuconnect.repository.UserAccountRepository
import org.springframework.stereotype.Service

@Service
class UserAuthService(val repository: UserAccountRepository) {
    fun authenticateUser(email : String, password : String) : UserAccountResponse{
        val userFound = repository.findByEmailAndPassword(email,password)
        when{
            userFound == null -> throw IllegalArgumentException("Usuario não encontrado!")
            else -> return userFound.toUserAccountResponse()
        }
    }
}