package com.aimgame.backend.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ForumPostRequestDto {
    
    private String title;

    private String content;

    private String author;

}
