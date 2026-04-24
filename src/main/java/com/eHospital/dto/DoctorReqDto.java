package com.eHospital.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
//dto needs no args coz it uses Jackson it creates empty object first and then set values.
public class DoctorReqDto {

    @NotBlank(message = "name required")
    private String name;

    @Email(message = "invalid email")
    private String email;

    private String specialization;

}
