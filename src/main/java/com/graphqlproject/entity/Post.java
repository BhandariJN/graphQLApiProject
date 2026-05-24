package com.graphqlproject.entity;

import com.graphqlproject.enums.PostStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("posts")
public class Post {
    @Id
    private Long id;
    private String title;
    private String content;
    private Long authorId;
    @Column("status")
    private String status = PostStatus.DRAFT.name();
}
