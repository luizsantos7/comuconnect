package com.example.comuconnect.exeception

class ResourceNotFoundException(message: String) : RuntimeException(message)

class BusinessException(message: String) : RuntimeException(message)

class ValidationException(message: String) : RuntimeException(message)