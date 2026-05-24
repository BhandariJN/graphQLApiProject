package com.graphqlproject.dto.input;

import com.graphqlproject.enums.PostStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreatePostInput {

    private String title;
    private String content;
    private Long authorId;
    private PostStatus status = PostStatus.DRAFT;

}
