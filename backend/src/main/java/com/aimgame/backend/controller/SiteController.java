package com.aimgame.backend.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.aimgame.backend.service.SiteService;
import com.aimgame.backend.dto.PageDto;
import com.aimgame.backend.dto.SiteDto;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/site")
@RequiredArgsConstructor
public class SiteController {

    private final SiteService siteService;

    @GetMapping("/sites")
    public List<SiteDto> getSites() {
        return siteService.getSites();
    }

    @GetMapping("/pages")
    public List<PageDto> getPages(@RequestParam Long siteId) {
        return siteService.getPages(siteId);
    }

    @GetMapping("/{siteId}")
    public SiteDto getSiteById(@PathVariable Long siteId) {
        return siteService.getSiteById(siteId);
    }

    @GetMapping("/{siteId}/pages/{pageId}")
    public PageDto getPageById(@PathVariable Long siteId, @PathVariable Long pageId) {
        return siteService.getPageById(siteId, pageId);
    }

}
