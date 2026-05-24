package com.graphqlproject.service;

import com.graphqlproject.dto.input.CreateAuthorInput;
import com.graphqlproject.dto.input.UpdateAuthorInput;
import com.graphqlproject.entity.Author;
import com.graphqlproject.exception.AuthorNotFoundException;
import com.graphqlproject.exception.DuplicateEmailException;
import com.graphqlproject.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository authorRepository;

    public Flux<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Mono<Author> getAuthorById(Long id) {
        return authorRepository.findById(id).switchIfEmpty(
                Mono.error(new AuthorNotFoundException("Author not found with id: " + id))
        );
    }

    public Mono<Author> saveAuthor(CreateAuthorInput input) {


        return authorRepository.findAuthorByEmail(input.getEmail()).flatMap(
                e -> Mono.<Author>error(new DuplicateEmailException("Email already exists: " + input.getEmail()))
        ).switchIfEmpty(
                Mono.defer(() -> {
                    Author author = new Author();
                    author.setName(input.getName().trim());
                    author.setEmail(input.getEmail().toLowerCase().trim());
                    author.setBio(input.getBio());
                    author.setWebsite(input.getWebsite());
                    return authorRepository.save(author);
                })
        );
    }

    public Mono<Author> updateAuthor(Long id, UpdateAuthorInput input) {
        return authorRepository.findById(id).switchIfEmpty(
                Mono.error(new AuthorNotFoundException("Author not found with id: " + id))
        ).flatMap(existingAuthor -> {
            if (input.getName() != null && !input.getName().isBlank()) {
                existingAuthor.setName(input.getName().trim());
            }
            if (input.getEmail() != null && !input.getEmail().isBlank()) {
                existingAuthor.setEmail(input.getEmail().trim());
            }
            if (input.getBio() != null && !input.getBio().isBlank()) {
                existingAuthor.setBio(input.getBio().trim());
            }
            if (input.getWebsite() != null && !input.getWebsite().isBlank()) {
                existingAuthor.setWebsite(input.getWebsite().trim());
            }
            return authorRepository.save(existingAuthor);
        });
    }

    public Mono<Boolean> deleteAuthor(Long id) {
        return authorRepository.findById(id).switchIfEmpty(
                Mono.error(new AuthorNotFoundException("Author not found with id: " + id))
        ).flatMap(author -> authorRepository.delete(author).thenReturn(true));
    }

}
