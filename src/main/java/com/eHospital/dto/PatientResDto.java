package com.eHospital.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
public class PatientResDto {

    private Long id;
    private String name;
    private int age;
    private String disease;
}
