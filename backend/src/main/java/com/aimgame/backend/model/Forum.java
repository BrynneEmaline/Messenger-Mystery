package com.aimgame.backend.model;

import java.sql.Timestamp;
import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Forum {
    
    private Long id;

    private String title;

    private String description;

    private Timestamp createdAt;

    private String creator;

    private List<ForumPost> posts;
}
