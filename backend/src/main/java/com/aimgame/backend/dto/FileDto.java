package com.aimgame.backend.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class FileDto {

    private Long id;

    private String path;

    private String name;

    private String type;

}
