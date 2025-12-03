package com.aimgame.backend.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import com.aimgame.backend.service.FileService;
import com.aimgame.backend.dto.FileDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/file")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @GetMapping("/files")
    public List<FileDto> getFiles(@RequestParam(required = false) String path) {
        String effectivePath = (path == null || path.isEmpty()) ? "ROOT" : path;
        return fileService.getFiles(effectivePath);
    }

    @GetMapping("/{fileId}")
    public FileDto getFileById(@PathVariable Long fileId) {
        return fileService.getFileById(fileId);
    }

}
