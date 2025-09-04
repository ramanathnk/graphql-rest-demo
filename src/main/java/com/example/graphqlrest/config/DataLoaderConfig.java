package com.example.graphqlrest.config;

import com.example.graphqlrest.model.Post;
import com.example.graphqlrest.service.PostService;
import org.dataloader.BatchLoaderWithContext;
import org.dataloader.DataLoader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.execution.DataLoaderRegistryConfigurer;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Configuration
public class DataLoaderConfig {

    @Bean
    public DataLoaderRegistryConfigurer dataLoaderRegistryConfigurer(PostService postService) {
        return registry -> {
            BatchLoaderWithContext<Long, List<Post>> batchLoader = (keys, ctx) ->
                CompletableFuture.supplyAsync(() -> {
                    // keys is a Collection<Long> of author IDs
                    Map<Long, List<Post>> map = postService.findPostsByAuthorIds((Collection<Long>) keys);
                    return map;
                });
            DataLoader<Long, List<Post>> postsLoader = DataLoader.newMappedDataLoader(batchLoader);
            registry.register("postsLoader", postsLoader);
        };
    }
}
