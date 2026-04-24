package com.eHospital.services;

import com.eHospital.dto.AppointmentReqDto;
import com.eHospital.dto.AppointmentResDto;
import lombok.RequiredArgsConstructor;

import java.util.List;

public interface AppointmentService {
    AppointmentResDto createAppointment(AppointmentReqDto appointmentReqDto);
    AppointmentResDto updateAppointment(Long id , AppointmentReqDto appointmentReqDto);
    AppointmentResDto getAppointmentById(Long id);
    List<AppointmentResDto> getAllAppointment();
    void deleteById(Long Id);
}
