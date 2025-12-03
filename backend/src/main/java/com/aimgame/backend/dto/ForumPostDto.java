package com.aimgame.backend.dto;

import java.sql.Timestamp;
import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ForumPostDto {
    
    private Long id;

    private String title;

    private Timestamp createdAt;

    private String content;

    private String author;

    private int likes;

    private int dislikes;

    private List<ForumCommentDto> comments;

}
