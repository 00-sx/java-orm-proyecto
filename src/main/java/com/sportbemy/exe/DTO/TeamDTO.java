package com.sportbemy.exe.DTO;

import lombok.Data;

@Data
public class TeamDTO {
    private Long id;
    private String name;
    private String description;
    private Long categoryId;
    private Long trainerId;
    private String logo;
    private Integer status;
}

