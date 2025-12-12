package com.sportbemy.exe.DTO;

import lombok.Data;

@Data
public class RegisterDTO {
    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private String document;
    private String phone;
    private String position;
    private String roleId;
}