package com.eHospital.dto;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Data
@RequiredArgsConstructor
@Getter
@Setter
public class AppointmentReqDto {

    private String date;
    private String time;
    private String reason;
    private Long doctorId;
    private Long patientId;
}
