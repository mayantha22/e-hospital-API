package com.eHospital.dto;

import com.eHospital.enums.Role;
import lombok.Data;

@Data
public class RegisterReqDto {
    private String username;
    private String password;
    private String email;
    private Role role;
}
