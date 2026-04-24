package com.eHospital.controller;

import com.eHospital.dto.DoctorReqDto;
import com.eHospital.dto.DoctorResDto;
import com.eHospital.entitie.Doctor;
import com.eHospital.services.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService){
        this.doctorService = doctorService;

    }

    @PostMapping
    public ResponseEntity<DoctorResDto> createDoctor(@Valid @RequestBody DoctorReqDto doctorReqDto){
        DoctorResDto response =  doctorService.createDoctor(doctorReqDto);
        return new ResponseEntity<>(response , HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResDto> getDocById(@PathVariable Long id){
        DoctorResDto response =  doctorService.getDocById(id);
        return new ResponseEntity<>(response , HttpStatus.OK);

    }

    @GetMapping
    public ResponseEntity<List<DoctorResDto>> getAllDoctors(){
        List<DoctorResDto> response =  doctorService.getalldoctors();
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorResDto> updateDoctor(@PathVariable Long id ,@Valid @RequestBody DoctorReqDto doctorReqDto){
        DoctorResDto response =  doctorService.updateDoctor(id , doctorReqDto);
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id){
        doctorService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }



}
