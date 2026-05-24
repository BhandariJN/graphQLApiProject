package com.graphqlproject.repository;

import com.graphqlproject.entity.Post;
import com.graphqlproject.enums.PostStatus;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface PostRepository extends ReactiveCrudRepository<Post, Long> {
    Flux<Post> findByAuthorId(Long authorId);

    Flux<Post> findPostByStatus(Mono<String> status);
}
