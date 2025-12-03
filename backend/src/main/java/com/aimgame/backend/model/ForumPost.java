package com.aimgame.backend.model;

import java.sql.Timestamp;
import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ForumPost {
    
    private Long id;

    private String title;

    private Timestamp createdAt;

    private String content;

    private String author;

    private int likes;

    private int dislikes;

    private List<ForumComment> comments;
}
