package com.aimgame.backend.service;

import java.util.List;

import com.aimgame.backend.dto.PageDto;
import com.aimgame.backend.dto.SiteDto;

public interface SiteService {

    List<SiteDto> getSites();

    List<PageDto> getPages(Long siteId);

    SiteDto getSiteById(Long siteId);

    PageDto getPageById(Long siteId, Long pageId);
    
}
