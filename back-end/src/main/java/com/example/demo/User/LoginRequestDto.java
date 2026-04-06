package com.example.demo.User;

import lombok.Data;

@Data
public class LoginRequestDto {

    private String email;

    private String password;

    private String name;
}
