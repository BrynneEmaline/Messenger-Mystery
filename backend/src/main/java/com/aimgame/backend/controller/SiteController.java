package com.aimgame.backend.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.aimgame.backend.service.SiteService;
import com.aimgame.backend.dto.PageResponseDto;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/site")
@RequiredArgsConstructor
public class SiteController {

    private final SiteService siteService;

    @GetMapping("/sites")
    public List<PageResponseDto> getSites() {
        return siteService.getSites();
    }
    
    @GetMapping("/{siteId}")
    public PageResponseDto getSiteById(@PathVariable Long siteId) {
        return siteService.getSiteById(siteId);
    }
    
    @GetMapping("/{siteId}/pages/{pageId}")
    public String getPageById(@PathVariable Long siteId, @PathVariable Long pageId) {
        return new String();
    }


}
