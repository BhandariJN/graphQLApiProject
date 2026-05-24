package com.graphqlproject.service;

import com.graphqlproject.dto.input.CreatePostInput;
import com.graphqlproject.dto.input.UpdatePostInput;
import com.graphqlproject.entity.Post;
import com.graphqlproject.enums.PostStatus;
import com.graphqlproject.exception.PostNotFoundException;
import com.graphqlproject.repository.AuthorRepository;
import com.graphqlproject.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class PostService {
    private final PostRepository postRepository;
    private final AuthorRepository authorRepository;

    public Flux<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public Mono<Post> getPostById(Long postId) {
        return postRepository.findById(postId).switchIfEmpty(
                Mono.error(new PostNotFoundException("Post not found with id: " + postId))
        );
    }

    public Flux<Post> getPostsByAuthorId(Long authorId) {
        return postRepository.findByAuthorId(authorId);
    }

    public Flux<Post> getPostByStatus(PostStatus status) {
        return postRepository.findPostByStatus(Mono.just(status.name()))
                .switchIfEmpty(
                        Mono.error(new PostNotFoundException("Post not found with status: " + status.name()))
                );
    }

    public Mono<Post> savePost(CreatePostInput createPostInput) {
        return authorRepository.findById(createPostInput.getAuthorId())
                .switchIfEmpty(Mono.error(new RuntimeException("Author not found with id: " + createPostInput.getAuthorId())))
                .flatMap(author -> {
                    Post post = new Post();
                    post.setTitle(createPostInput.getTitle().trim());
                    post.setContent(createPostInput.getContent().trim());
                    post.setAuthorId(createPostInput.getAuthorId());
                    post.setStatus(
                            createPostInput.getStatus() != null ? createPostInput.getStatus().name() : PostStatus.DRAFT.name()
                    );
                    return postRepository.save(post);
                });

    }

    public Mono<Post> updatePost(Long id, UpdatePostInput updatePostInput) {
        return postRepository.findById(id).switchIfEmpty(
                        Mono.error(new PostNotFoundException("Post not found with id: " + id)))
                .flatMap(existingPost -> {
                    if (updatePostInput.getTitle() != null && !updatePostInput.getTitle().isBlank()) {
                        existingPost.setTitle(updatePostInput.getTitle().trim());
                    }
                    if (updatePostInput.getContent() != null && !updatePostInput.getContent().isBlank()) {
                        existingPost.setContent(updatePostInput.getContent().trim());
                    }
                    if (updatePostInput.getStatus() != null) {
                        existingPost.setStatus(updatePostInput.getStatus().name());
                    }
                    return postRepository.save(existingPost);

                });
    }

    public Mono<Boolean> deletePost(Long postId) {
        return postRepository.findById(postId)
                .switchIfEmpty(Mono.error(new PostNotFoundException("Post not found with id: " + postId)))
                .flatMap(post -> postRepository.delete(post)
                        .thenReturn(true));
    }
}
