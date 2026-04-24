package com.eHospital.controller;

import com.eHospital.dto.PatientReqDto;
import com.eHospital.dto.PatientResDto;
import com.eHospital.entitie.Patient;
import com.eHospital.repository.PatientRepo;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.eHospital.services.PatientService;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService){
        this.patientService = patientService;
    }

    @PostMapping
    public PatientResDto createPatient(@Valid  @RequestBody PatientReqDto patientReqDto) {
        return patientService.createPatient(patientReqDto);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id){
        patientService.deleteById(id);
    }

    @GetMapping("/{id}")
    public PatientResDto getPatientById(@PathVariable Long id){
        return patientService.getPatientById(id);
    }

    @GetMapping
    public List<PatientResDto> getPatients(){
        return patientService.getAllPatients();
    }

    @PutMapping("/{id}")
    public PatientResDto updatePatient(@PathVariable Long id ,@Valid @RequestBody PatientReqDto patientReqDto){
        return patientService.updatePatient(id , patientReqDto );
    }

    @GetMapping("/search")
    public ResponseEntity<List<PatientResDto>> getPatientByDisease(@RequestParam(required = false) String disease){
        List<PatientResDto> response =  patientService.getPatientByDisease(disease);
        return new ResponseEntity<>(response , HttpStatus.OK);

    }

    @GetMapping("/pagination")
    public ResponseEntity<Page<PatientResDto>> getPatientsByPages(@RequestParam(defaultValue = "0") int page , @RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "id") String sortBy , @RequestParam(defaultValue = "asc") String direction){
        Page<PatientResDto> patientPage = patientService.getAllPatientsByPage(page , size , sortBy , direction);
        return new ResponseEntity<>(patientPage , HttpStatus.OK);

    }

}
