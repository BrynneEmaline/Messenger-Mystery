package com.aimgame.backend.service;

import com.aimgame.backend.dto.FileDto;

import java.util.List;

public interface FileService {

    List<FileDto> getFiles(String path);

    FileDto getFileById(Long fileId);

}
