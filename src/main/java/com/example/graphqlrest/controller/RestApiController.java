package com.example.graphqlrest.controller;

import com.example.graphqlrest.model.Post;
import com.example.graphqlrest.model.User;
import com.example.graphqlrest.service.PostService;
import com.example.graphqlrest.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
public class RestApiController {

    private final UserService userService;
    private final PostService postService;

    public RestApiController(UserService userService, PostService postService) {
        this.userService = userService;
        this.postService = postService;
    }

    // REST endpoints that mirror GraphQL data:
    @GetMapping("/users")
    public List<User> getUsers() { return userService.findAll(); }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return userService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/users")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User saved = userService.create(user);
        return ResponseEntity.created(URI.create("/api/users/" + saved.getId())).body(saved);
    }

    @GetMapping("/posts")
    public List<Post> getPosts() { return postService.findAll(); }

    @GetMapping("/posts/{id}")
    public ResponseEntity<Post> getPost(@PathVariable Long id) {
        return postService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/posts")
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        Post saved = postService.create(post);
        return ResponseEntity.created(URI.create("/api/posts/" + saved.getId())).body(saved);
    }
}
