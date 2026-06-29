package com.smartfood.dto;

import com.smartfood.entity.Role;
import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private Role role;

}

