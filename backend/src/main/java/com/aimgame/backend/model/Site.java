package com.aimgame.backend.model;

import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Site {

    private Long id;

    private String title;

    private List<Page> pages;

    private String url;
    
    private String siteType;
    
}
