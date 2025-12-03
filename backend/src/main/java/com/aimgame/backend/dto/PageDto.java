package com.aimgame.backend.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PageDto {
    
    private Long siteId;

    private Long id;

    private String title;

    private String content;

    private String url;

    private String pageType;

}
