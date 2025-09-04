package com.example.graphqlrest.repository;

import com.example.graphqlrest.model.Post;
import com.example.graphqlrest.model.User;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class DataRepository {

    private final Map<Long, User> users = new HashMap<>();
    private final Map<Long, Post> posts = new HashMap<>();

    @PostConstruct
    public void init() {
        users.put(1L, new User(1L, "Alice"));
        users.put(2L, new User(2L, "Bob"));
        users.put(3L, new User(3L, "Carol"));

        posts.put(1L, new Post(1L, "Hello World", "First post content", 1L));
        posts.put(2L, new Post(2L, "Spring GraphQL", "Using Spring for GraphQL", 1L));
        posts.put(3L, new Post(3L, "Dataloader tips", "Batching example", 2L));
    }

    // User accessors
    public Optional<User> findUserById(Long id) { return Optional.ofNullable(users.get(id)); }
    public List<User> findAllUsers() { return new ArrayList<>(users.values()); }
    public User saveUser(User user) {
        long id = users.keySet().stream().max(Long::compare).orElse(0L) + 1;
        user.setId(id);
        users.put(id, user);
        return user;
    }

    // Post accessors
    public Optional<Post> findPostById(Long id) { return Optional.ofNullable(posts.get(id)); }
    public List<Post> findAllPosts() { return new ArrayList<>(posts.values()); }
    public Post savePost(Post post) {
        long id = posts.keySet().stream().max(Long::compare).orElse(0L) + 1;
        post.setId(id);
        posts.put(id, post);
        return post;
    }

    // Batch helper used by DataLoader
    public Map<Long, List<Post>> findPostsByAuthorIds(Collection<Long> authorIds) {
        return posts.values().stream()
                .filter(p -> authorIds.contains(p.getAuthorId()))
                .collect(Collectors.groupingBy(Post::getAuthorId));
    }
}
