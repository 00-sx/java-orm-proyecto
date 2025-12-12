package com.sportbemy.exe.DTO;
import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private String document;
    private String phone;
    private String position;
    private String playerStatus;
    private Long roleId;
    private Long teamId;
    private Long categoryId;
}

