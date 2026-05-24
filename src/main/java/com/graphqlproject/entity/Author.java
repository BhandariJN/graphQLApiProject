package com.graphqlproject.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("authors")
public class Author {

    @Id
    private Long id;
    private String name;
    private String email;
    private String bio;
    private String website;
}
