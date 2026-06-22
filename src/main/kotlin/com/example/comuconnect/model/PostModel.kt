package com.example.comuconnect.model


import jakarta.persistence.*

@Entity
@Table(name = "post")
data class PostModel(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0L,

    @Column(nullable = false)
    val title: String = "",

    @Column(columnDefinition = "TEXT")
    val body: String = "",

    @Column(columnDefinition = "TEXT")
    val content: String = "",

    @Column(nullable = false)
    val createdDate: String = "",

    @Column(nullable = false)
    val isModified: Boolean = false,

    @Column(nullable = false)
    val commentsCount: Long = 0L,

    @Column(nullable = false)
    val likes: Long = 0L,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_owner_id", nullable = false)
    val userOwner: UserAccount
)