package com.graphqlproject.controller;

import com.graphqlproject.dto.input.CreatePostInput;
import com.graphqlproject.dto.input.UpdatePostInput;
import com.graphqlproject.entity.Post;
import com.graphqlproject.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Controller
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @QueryMapping(name = "posts")
    public Flux<Post> allPosts() {
        return postService.getAllPosts();
    }

    @QueryMapping(name = "post")
    public Mono<Post> postById(@Argument Long id) {
        return postService.getPostById(id);
    }

    @MutationMapping
    public Mono<Post> createPost(@Argument CreatePostInput input) {
        return postService.savePost(input);
    }

    @MutationMapping
    public Mono<Post> updatePost(@Argument Long id, @Argument UpdatePostInput input) {
        return postService.updatePost(id, input);
    }

    @MutationMapping
    public Mono<Boolean> deletePost(@Argument Long id) {
        return postService.deletePost(id);
    }
}
