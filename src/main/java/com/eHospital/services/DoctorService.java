package com.eHospital.services;

import com.eHospital.dto.DoctorReqDto;
import com.eHospital.dto.DoctorResDto;
import com.eHospital.entitie.Appointment;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface DoctorService {
     DoctorResDto createDoctor(DoctorReqDto doctorReqDto);
     List<DoctorResDto>  getalldoctors();
     DoctorResDto getDocById(Long id);
     DoctorResDto updateDoctor(Long id , DoctorReqDto doctorReqDto);
     void deleteById(Long id);

}
