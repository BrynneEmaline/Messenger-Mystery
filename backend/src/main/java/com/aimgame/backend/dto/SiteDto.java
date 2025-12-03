package com.aimgame.backend.dto;

import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SiteDto {

    private Long id;

    private String title;

    private List<PageDto> pages;

    private String url;
    
    private String siteType;
}
