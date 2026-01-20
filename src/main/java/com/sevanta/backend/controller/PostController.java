package com.sevanta.backend.controller;

import com.sevanta.backend.model.Post;
import com.sevanta.backend.model.User;
import com.sevanta.backend.payload.ApiResponse;
import com.sevanta.backend.repository.PostRepository;
import com.sevanta.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired PostRepository postRepository;
    @Autowired UserRepository userRepository;

    @GetMapping
    public ResponseEntity<?> getAllPosts() {
        List<Post> posts = postRepository.findAll();
        // Format response disamakan: { message: "...", data: [...] }
        return ResponseEntity.ok(new ApiResponse<>(false, "Daftar semua post", posts));
    }

    @PostMapping
    public ResponseEntity<?> createPost(@RequestBody Post postRequest) {
        // Ambil user yang sedang login dari Security Context
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        postRequest.setUser(user);
        Post newPost = postRepository.save(postRequest);

        return ResponseEntity.status(201)
                .body(new ApiResponse<>(false, "Post berhasil dibuat", newPost));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPostById(@PathVariable Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        return ResponseEntity.ok(new ApiResponse<>(false, "Detail post", post));
    }
}