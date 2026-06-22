package com.example.comuconnect.controller


import com.example.comuconnect.dto.post.PostRequest
import com.example.comuconnect.dto.post.PostResponse
import com.example.comuconnect.service.PostService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/posts")
class PostController(val postService: PostService) {

    @GetMapping
    fun getAllPosts(): ResponseEntity<List<PostResponse>> {
        return ResponseEntity.ok(postService.findAllPosts())
    }

    @GetMapping("/user/{id}")
    fun getAllPostsByUserId(@PathVariable id: String): ResponseEntity<List<PostResponse>> {
        return ResponseEntity.ok(postService.findAllPostByUserId(userId = id))
    }

    @GetMapping("/search")
    fun searchPostByTitle(@RequestParam title: String): ResponseEntity<PostResponse> {
        return ResponseEntity.ok(postService.findPostByTitle(title = title))
    }

    @PostMapping
    fun createPost(@RequestBody request: PostRequest): ResponseEntity<PostResponse> {
        val createdPost = postService.createPost(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPost)
    }

    @PutMapping("/{id}")
    fun updatePost(
        @PathVariable id: Long,
        @RequestBody request: PostRequest
    ): ResponseEntity<PostResponse> {
        val updatedPost = postService.updatePost(id, request)
        return ResponseEntity.ok(updatedPost)
    }

    @DeleteMapping("/{id}")
    fun deletePost(
        @PathVariable id: Long,
        @RequestParam userId: Long
    ): ResponseEntity<Void> {
        postService.deletePost(id, userId)
        return ResponseEntity.noContent().build()
    }

    @PostMapping("/{id}/like")
    fun likePost(
        @PathVariable id: Long,
        @RequestParam userId: Long
    ): ResponseEntity<PostResponse> {
        val likedPost = postService.likePost(id, userId)
        return ResponseEntity.ok(likedPost)
    }

    @PostMapping("/{id}/unlike")
    fun unlikePost(
        @PathVariable id: Long,
        @RequestParam userId: Long
    ): ResponseEntity<PostResponse> {
        val unlikedPost = postService.unlikePost(id, userId)
        return ResponseEntity.ok(unlikedPost)
    }
}