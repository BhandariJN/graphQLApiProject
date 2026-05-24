package com.graphqlproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@SpringBootApplication
@EnableR2dbcRepositories(basePackages = "com.graphqlproject.repository")
public class GraphQlProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(GraphQlProjectApplication.class, args);
    }

}
