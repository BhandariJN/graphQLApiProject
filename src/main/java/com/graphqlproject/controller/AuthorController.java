package com.graphqlproject.controller;

import com.graphqlproject.dto.input.CreateAuthorInput;
import com.graphqlproject.dto.input.UpdateAuthorInput;
import com.graphqlproject.entity.Author;
import com.graphqlproject.entity.Post;
import com.graphqlproject.service.AuthorService;
import com.graphqlproject.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Controller
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService authorService;
    private final PostService postService;


    @QueryMapping(name = "authors")
    public Flux<Author> getAuthors() {
        return authorService.getAllAuthors();
    }

    @QueryMapping(name = "author")
    public Mono<Author> getAuthorById(@Argument Long id) {
        return authorService.getAuthorById(id);
    }

    @MutationMapping
    public Mono<Author> createAuthor(@Argument CreateAuthorInput input) {
        return authorService.saveAuthor(input);
    }

    @MutationMapping
    public Mono<Author> updateAuthor(@Argument Long id, @Argument UpdateAuthorInput input) {
        return authorService.updateAuthor(id, input);

    }


    @SchemaMapping(typeName = "Author", field = "posts")
    public Flux<Post> getPosts(Author author) {
        return postService.getPostsByAuthorId(author.getId());
    }

}
