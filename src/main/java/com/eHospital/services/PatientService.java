package com.eHospital.services;

import com.eHospital.dto.PatientReqDto;
import com.eHospital.dto.PatientResDto;
import com.eHospital.entitie.Patient;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

//this is a interface so you need to write methods here we can implement that methods in implementation class
//ALL methods inside an interface are automatically public
public interface PatientService {
     PatientResDto createPatient(PatientReqDto patientReqDto);
     List<PatientResDto> getAllPatients();
     PatientResDto getPatientById(Long id);
     void deleteById(Long id);
     PatientResDto updatePatient(Long id , PatientReqDto patientReqDto);
     List<PatientResDto> getPatientByDisease(String disease);
     Page<PatientResDto> getAllPatientsByPage(int page , int size , String sortBy , String direction);


}
