package com.eHospital.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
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
public class PatientReqDto {

    @NotBlank(message = "name required")
    private String name;

    @Min(0)
    @Max(100)
    private int age;

    private String disease;

    /*  WE CAN ADD BETTER MIN AND MAX LIKE THIS
    @Min(value = 25, message = "Minimum age is 25")
    @Max(value = 70, message = "Maximum age is 70") */

}
