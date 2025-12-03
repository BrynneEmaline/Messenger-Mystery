package com.aimgame.backend.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Page {

    private Long siteId;

    private Long id;

    private String title;

    private String content;

    private String url;

    private String pageType;
    
}
