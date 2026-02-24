package com.example.evolvejvm.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class User {


    private Integer user_id;

    private String user_name;

    private String user_password;

    private String user_loginTime;
}
