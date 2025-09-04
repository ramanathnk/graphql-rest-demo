package com.example.graphqlrest.controller;

import com.example.graphqlrest.model.Post;
import com.example.graphqlrest.model.User;
import com.example.graphqlrest.service.PostService;
import com.example.graphqlrest.service.UserService;
import graphql.schema.DataFetchingEnvironment;
import org.dataloader.DataLoader;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Controller
public class GraphQLController {

    private final UserService userService;
    private final PostService postService;

    public GraphQLController(UserService userService, PostService postService) {
        this.userService = userService;
        this.postService = postService;
    }

    @QueryMapping
    public User userById(@Argument Long id) {
        return userService.findById(id).orElse(null);
    }

    @QueryMapping
    public List<User> users() {
        return userService.findAll();
    }

    @QueryMapping
    public List<Post> posts() {
        return postService.findAll();
    }

    // Field resolver for User.posts using DataLoader to avoid N+1
    @SchemaMapping(typeName = "User", field = "posts")
    public CompletableFuture<List<Post>> posts(User user, DataFetchingEnvironment env) {
        @SuppressWarnings("unchecked")
        DataLoader<Long, List<Post>> loader = env.getDataLoader("postsLoader");
        return loader.load(user.getId());
    }
}
