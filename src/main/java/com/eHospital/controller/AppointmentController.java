package com.eHospital.controller;

import com.eHospital.dto.AppointmentReqDto;
import com.eHospital.dto.AppointmentResDto;
import com.eHospital.services.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('PATIENT')")
    public ResponseEntity<AppointmentResDto> createAppointment(@Valid  @RequestBody AppointmentReqDto appointmentReqDto){
        AppointmentResDto response = appointmentService.createAppointment(appointmentReqDto);
        return new ResponseEntity<>(response , HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('PATIENT') or hasAuthority('DOCTOR')")
    public ResponseEntity<AppointmentResDto> getAppointment(@PathVariable Long id){
        AppointmentResDto response =  appointmentService.getAppointmentById(id);
        return new ResponseEntity<>(response , HttpStatus.OK);

    }

    @GetMapping
    @PreAuthorize("hasAuthority('PATIENT') or hasAuthority('DOCTOR')")
    public ResponseEntity<List<AppointmentResDto>> getAllAppointment(){
        List<AppointmentResDto> response =  appointmentService.getAllAppointment();
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('PATIENT')")
    public ResponseEntity<AppointmentResDto> updateAppointment(@PathVariable Long id ,@Valid @RequestBody AppointmentReqDto appointmentReqDto){
        AppointmentResDto response = appointmentService.updateAppointment(id , appointmentReqDto);
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('PATIENT')")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id){
        appointmentService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }
}
