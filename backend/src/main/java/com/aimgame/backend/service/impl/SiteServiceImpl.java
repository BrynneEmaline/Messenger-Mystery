package com.aimgame.backend.service.impl;
import java.util.List;

import com.aimgame.backend.dto.PageDto;
import com.aimgame.backend.dto.SiteDto;
import com.aimgame.backend.service.SiteService;

public class SiteServiceImpl implements SiteService {
    
    List<SiteDto> getSites();

    List<PageDto> getPages(Long siteId);

    SiteDto getSiteById(Long siteId);

    PageDto getPageById(Long siteId, Long pageId);
    
}
