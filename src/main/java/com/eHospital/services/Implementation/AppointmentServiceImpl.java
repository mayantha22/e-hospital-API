package com.eHospital.services.Implementation;

import com.eHospital.dto.AppointmentReqDto;
import com.eHospital.dto.AppointmentResDto;
import com.eHospital.entitie.Appointment;
import com.eHospital.entitie.Doctor;
import com.eHospital.entitie.Patient;
import com.eHospital.exception.AppointmentNotFoundException;
import com.eHospital.exception.DoctorNotFoundException;
import com.eHospital.exception.PatientNotFoundException;
import com.eHospital.repository.AppointmentRepo;
import com.eHospital.repository.DoctorRepo;
import com.eHospital.repository.PatientRepo;
import com.eHospital.services.AppointmentService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepo appointmentRepo;
    private final DoctorRepo doctorRepo;
    private final PatientRepo patientRepo;

    public AppointmentServiceImpl(AppointmentRepo appointmentRepo, DoctorRepo doctorRepo, PatientRepo patientRepo) {
        this.appointmentRepo = appointmentRepo;
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
    }


    @Override
    @Transactional
    public AppointmentResDto createAppointment(AppointmentReqDto appointmentReqDto) {
        Appointment appointment = new Appointment();


        appointment.setDate(appointmentReqDto.getDate());
        appointment.setTime(appointmentReqDto.getTime());
        appointment.setReason(appointmentReqDto.getReason());

        Doctor doctor =  doctorRepo.findById(appointmentReqDto.getDoctorId()).orElseThrow(()-> new DoctorNotFoundException("Doctor not found"));
        appointment.setDoctor(doctor);

        Patient patient = patientRepo.findById(appointmentReqDto.getPatientId()).orElseThrow(()-> new PatientNotFoundException("Patient not found"));
        appointment.setPatient(patient);

        Appointment savedAppointment = appointmentRepo.save(appointment);

        return toDto(savedAppointment);

    }

    @Override
    public AppointmentResDto updateAppointment(Long id, AppointmentReqDto appointmentReqDto) {
        Appointment appointment = appointmentRepo.findById(id).orElseThrow(() -> new AppointmentNotFoundException("appointment not found"));

        appointment.setDate(appointmentReqDto.getDate());
        appointment.setTime(appointmentReqDto.getTime());
        appointment.setReason(appointmentReqDto.getReason());

        appointment.setDoctor(doctorRepo.findById(appointmentReqDto.getDoctorId())
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with this id")));

        appointment.setPatient(patientRepo.findById(appointmentReqDto.getPatientId())
                .orElseThrow(()-> new PatientNotFoundException("Patient not found with this id")));

        Appointment savedAppointment = appointmentRepo.save(appointment);

        return toDto(savedAppointment);

    }

    @Override
    public AppointmentResDto getAppointmentById(Long id) {
        Appointment appointment = appointmentRepo.findById(id).orElseThrow(()-> new AppointmentNotFoundException("not found appointment with this id"));
        return toDto(appointment);
    }

    @Override
    public List<AppointmentResDto> getAllAppointment() {

        List<Appointment> appointmentList  = appointmentRepo.findAll();
        List<AppointmentResDto> appointmentResDtoList = new ArrayList<>();

        for(Appointment appointment : appointmentList){
            appointmentResDtoList.add(toDto(appointment));
        }

        return appointmentResDtoList;
    }

    @Override
    public void deleteById(Long id) {
        Appointment appointment = appointmentRepo.findById(id).orElseThrow(()-> new AppointmentNotFoundException("not found the appointment"));
        appointmentRepo.delete(appointment);
        // we can use this also
        // appointmentRepo.deleteById(id);
    }

    private AppointmentResDto toDto(Appointment appointment){

        AppointmentResDto appointmentResDto = new AppointmentResDto();

        appointmentResDto.setId(appointment.getId());
        appointmentResDto.setDate(appointment.getDate());
        appointmentResDto.setTime(appointment.getTime());
        appointmentResDto.setReason(appointment.getReason());
        appointmentResDto.setDoctorName(appointment.getDoctor().getName());
        appointmentResDto.setPatientName(appointment.getPatient().getName());

        return appointmentResDto;

    }

//    private Appointment toEntity(AppointmentResDto appointmentResDto){
//
//        Appointment appointment = new Appointment();
//
//        appointment.setId(appointmentResDto.getId());
//        appointment.setDate(appointmentResDto.getDate());
//        appointment.setTime(appointmentResDto.getTime());
//        appointment.setReason(appointmentResDto.getReason());
//        appointment.setDoctor( doctorRepo.findById(appointmentResDto.getId())
//                .orElseThrow(()-> new DoctorNotFoundException("Doctor not found with this id")));
//        appointment.setPatient( patientRepo.findById(appointmentResDto.getId())
//                .orElseThrow(()-> new PatientNotFoundException("Patient not found with this id")));
//
//
//
//
//
//        return appointment;
//    }


}
