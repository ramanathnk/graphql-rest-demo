package com.example.graphqlrest.service;

import com.example.graphqlrest.model.Post;
import com.example.graphqlrest.repository.DataRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class PostService {
    private final DataRepository repo;
    public PostService(DataRepository repo) { this.repo = repo; }

    public Optional<Post> findById(Long id) { return repo.findPostById(id); }
    public List<Post> findAll() { return repo.findAllPosts(); }
    public Post create(Post p) { return repo.savePost(p); }

    // used by DataLoader to batch fetch posts by multiple author IDs
    public Map<Long, List<Post>> findPostsByAuthorIds(Collection<Long> authorIds) {
        return repo.findPostsByAuthorIds(authorIds);
    }
}
