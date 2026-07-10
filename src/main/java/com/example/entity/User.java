package com.example.entity;

import lombok.Data;

import java.util.Date;

@Data
public class User {

    private Long id;

    private String username;

    private String password;

    private String nickname;

    private String avatar;

    private Date createTime;

    private String role;

}