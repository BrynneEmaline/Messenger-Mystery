package com.aimgame.backend.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ForumCommentRequestDto {

    private String content;

    private String author;

}
