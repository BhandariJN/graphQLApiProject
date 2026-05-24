package com.graphqlproject.dto.input;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateAuthorInput {

    private String name;
    private String email;
    private String bio;
    private String website;

}
