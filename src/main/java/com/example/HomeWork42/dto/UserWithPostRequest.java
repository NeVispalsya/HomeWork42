package com.example.HomeWork42.dto;

import lombok.Data;

@Data
public class UserWithPostRequest {
    private String name;
    private String email;
    private String title;
    private String content;
}