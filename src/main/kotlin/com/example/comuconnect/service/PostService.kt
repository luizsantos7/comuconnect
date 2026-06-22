package com.example.comuconnect.service


import com.example.comuconnect.dto.mapper.toPostResponse
import com.example.comuconnect.dto.post.PostRequest
import com.example.comuconnect.dto.post.PostResponse
import com.example.comuconnect.exeception.BadRequestException
import com.example.comuconnect.exeception.EmptyContentException
import com.example.comuconnect.exeception.NotFoundException
import com.example.comuconnect.exeception.UnauthorizedException
import com.example.comuconnect.model.PostModel
import com.example.comuconnect.repository.PostRepository
import com.example.comuconnect.repository.UserAccountRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Service
class PostService(
    val postRepository: PostRepository,
    val userRepository: UserAccountRepository,
) {

    fun findAllPostByUserId(userId: String): List<PostResponse> {
        val userExists = userRepository.existsById(userId.toLong())
        if (!userExists) {
            throw NotFoundException("Usuário não encontrado!")
        }

        val posts = postRepository.findAllByUserOwnerId(userId = userId.toLong())
        return when {
            posts.isEmpty() -> throw EmptyContentException("Não há nenhum post publicado ainda!")
            else -> posts.map { it.toPostResponse() }
        }
    }

    fun findPostByTitle(title: String): PostResponse {
        return postRepository.findByTitle(title = title)?.toPostResponse()
            ?: throw NotFoundException("Post não encontrado!")
    }

    fun findAllPosts(): List<PostResponse> {
        val posts = postRepository.findAll()
        return when {
            posts.isEmpty() -> throw EmptyContentException("Nenhum post encontrado!")
            else -> posts.map { it.toPostResponse() }
        }
    }

    fun createPost(request: PostRequest): PostResponse {
        val user = userRepository.findById(request.userOwnerId)
            .orElseThrow { NotFoundException("Usuário não encontrado!") }

        if (!user.active) {
            throw BadRequestException("Usuário inativo não pode criar posts!")
        }

        val newPost = PostModel(
            id = 0L,
            title = request.title,
            body = request.body,
            content = request.content,
            createdDate = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME),
            isModified = false,
            commentsCount = 0L,
            likes = 0L,
            userOwner = user
        )

        val savedPost = postRepository.save(newPost)
        return savedPost.toPostResponse()
    }

    fun updatePost(postId: Long, request: PostRequest): PostResponse {
        val existingPost = postRepository.findById(postId)
            .orElseThrow { NotFoundException("Post não encontrado!") }

        val user = userRepository.findById(request.userOwnerId)
            .orElseThrow { NotFoundException("Usuário não encontrado!") }

        if (existingPost.userOwner.id != request.userOwnerId) {
            throw UnauthorizedException("Você não tem permissão para atualizar este post!")
        }

        if (!user.active) {
            throw BadRequestException("Usuário inativo não pode atualizar posts!")
        }

        val updatedPost = existingPost.copy(
            title = request.title,
            body = request.body,
            content = request.content,
            isModified = true
        )

        val savedPost = postRepository.save(updatedPost)
        return savedPost.toPostResponse()
    }

    fun deletePost(postId: Long, userId: Long) {
        val post = postRepository.findById(postId)
            .orElseThrow { NotFoundException("Post não encontrado!") }

        val userExists = userRepository.existsById(userId)
        if (!userExists) {
            throw NotFoundException("Usuário não encontrado!")
        }

        if (post.userOwner.id != userId) {
            throw UnauthorizedException("Você não tem permissão para deletar este post!")
        }

        postRepository.deleteById(postId)
    }

    fun likePost(postId: Long, userId: Long): PostResponse {
        val userExists = userRepository.existsById(userId)
        if (!userExists) {
            throw NotFoundException("Usuário não encontrado!")
        }

        val post = postRepository.findById(postId)
            .orElseThrow { NotFoundException("Post não encontrado!") }

        val updatedPost = post.copy(likes = post.likes + 1)
        val savedPost = postRepository.save(updatedPost)

        return savedPost.toPostResponse()
    }

    fun unlikePost(postId: Long, userId: Long): PostResponse {
        val userExists = userRepository.existsById(userId)
        if (!userExists) {
            throw NotFoundException("Usuário não encontrado!")
        }

        val post = postRepository.findById(postId)
            .orElseThrow { NotFoundException("Post não encontrado!") }

        if (post.likes <= 0) {
            throw BadRequestException("Post não possui likes para remover!")
        }

        val updatedPost = post.copy(likes = post.likes - 1)
        val savedPost = postRepository.save(updatedPost)

        return savedPost.toPostResponse()
    }
}