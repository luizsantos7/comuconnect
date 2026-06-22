package com.example.comuconnect.repository

import com.example.comuconnect.model.PostModel
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PostRepository : JpaRepository<PostModel, Long> {
    fun findAllByUserOwnerId(userId: Long): List<PostModel>

    fun findByTitle(title: String): PostModel?

    fun findByTitleContainingIgnoreCase(title: String): List<PostModel>
}
