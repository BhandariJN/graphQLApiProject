package com.graphqlproject.exception;

public class AuthorNotFoundException extends RuntimeException {
    public AuthorNotFoundException(String s) {
        super(s);
    }
}
