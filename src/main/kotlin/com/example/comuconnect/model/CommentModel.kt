package com.example.comuconnect.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "comment")
data class CommentModel(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0L,

    val body: String = "",

    val createdDate: String = "",

    val isModified: Boolean = false,

    @Column(nullable = false)
    val likes: Long = 0L,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_owner_id", nullable = false)
    val userOwner: UserAccount,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_father_id", nullable = false)
    val fatherPost: PostModel
)