package com.example.comuconnect.model


import jakarta.persistence.*

@Entity
@Table(name = "post")
data class PostModel(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0L,

    val title: String = "",
    val body: String = "",
    val content: String = "",
    val createdDate: String = "",
    val isModified: Boolean = false,
    val commentsCount: Long = 0L,
    val likes: Long = 0L,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_owner_id", nullable = false)
    val userOwner: UserAccount = UserAccount(),

    @OneToMany(mappedBy = "fatherPost", cascade = [CascadeType.ALL])
    val comments: List<CommentModel> = emptyList()
)