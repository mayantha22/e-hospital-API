package com.eHospital.dto;


import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
public class DoctorResDto {

    private Long id;
    private String name;
    private String email;
    private String specialization;
    private List<AppointmentResDto> docAppointments;

}
