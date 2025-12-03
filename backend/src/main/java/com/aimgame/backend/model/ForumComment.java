package com.aimgame.backend.model;

import java.sql.Timestamp;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ForumComment {
    
    private Long id;

    private String content;

    private String author;

    private Timestamp createdAt;

    private int likes;

    private int dislikes;
}
