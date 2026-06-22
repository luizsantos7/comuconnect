package com.example.comuconnect.exeception

class ResourceNotFoundException(message: String) : RuntimeException(message)

class BusinessException(message: String) : RuntimeException(message)

class ValidationException(message: String) : RuntimeException(message)

class EmptyContentException(message: String) : RuntimeException(message)

class NotFoundException(message: String) : RuntimeException(message)

class UnauthorizedException(message: String) : RuntimeException(message)

class BadRequestException(message: String) : RuntimeException(message)