package com.smartfood.dto;

import com.smartfood.entity.Role;
import lombok.Data;

@Data
public class RegisterRequest {

    private String fullName;

    private String email;

    private String phoneNumber;

    private String password;

    private Role role;

}