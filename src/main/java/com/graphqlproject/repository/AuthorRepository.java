package com.graphqlproject.repository;

import com.graphqlproject.entity.Author;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface AuthorRepository extends ReactiveCrudRepository<Author, Long> {

    Mono<Author> findAuthorByEmail(String email);
}
