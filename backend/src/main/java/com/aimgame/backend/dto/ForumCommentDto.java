package com.aimgame.backend.dto;

import java.sql.Timestamp;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ForumCommentDto {
    
    private Long id;

    private Timestamp createdAt;

    private String author;

    private String content;

    private int likes;

    private int dislikes;

}
