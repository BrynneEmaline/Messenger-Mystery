package com.aimgame.backend.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class FileItem {

    private Long id;
    
    private String path;

    private String name;

    private long size;

    private String type;
}
