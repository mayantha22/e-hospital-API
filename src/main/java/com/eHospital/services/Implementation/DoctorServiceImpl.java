package com.eHospital.services.Implementation;

import com.eHospital.dto.AppointmentResDto;
import com.eHospital.dto.DoctorReqDto;
import com.eHospital.dto.DoctorResDto;
import com.eHospital.entitie.Appointment;
import com.eHospital.entitie.Doctor;
import com.eHospital.exception.DoctorNotFoundException;
import com.eHospital.exception.PatientNotFoundException;
import com.eHospital.repository.DoctorRepo;
import com.eHospital.services.DoctorService;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.ArrayList;
import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepo doctorRepo;

    public DoctorServiceImpl(DoctorRepo doctorRepo){
        this.doctorRepo = doctorRepo;
    }

    @Override
    public DoctorResDto createDoctor(DoctorReqDto doctorReqDto) {

        Doctor doctor = new Doctor();

        doctor.setName(doctorReqDto.getName());
        doctor.setEmail(doctorReqDto.getEmail());
        doctor.setSpecialization(doctorReqDto.getSpecialization());

        Doctor savedDoc = doctorRepo.save(doctor);

        return toDto(savedDoc);




    }

    @Override
    public List<DoctorResDto> getalldoctors() {
        List<Doctor> doctors = doctorRepo.findAll();
        List<DoctorResDto> docDtos =  new ArrayList<>();

        for(Doctor doctor : doctors){
            docDtos.add(toDto(doctor)) ;

        }

        return docDtos;
    }

    @Override
    public DoctorResDto getDocById(Long id) {
        Doctor doctor = doctorRepo.findById(id) .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with id - " + id ));

        return toDto(doctor);

    }

    @Override
    public DoctorResDto updateDoctor(Long id, DoctorReqDto doctorReqDto) {
        Doctor doctor = doctorRepo.findById(id) .orElseThrow(()-> new DoctorNotFoundException("Doctor NOT FOUND with id- " + id ));

        doctor.setName(doctorReqDto.getName());
        doctor.setEmail(doctorReqDto.getEmail());
        doctor.setSpecialization(doctorReqDto.getSpecialization());

        Doctor savedDoc = doctorRepo.save(doctor);

        return toDto(savedDoc);
    }

    @Override
    public void deleteById(Long id) {
        Doctor doctor = doctorRepo.findById(id).orElseThrow(() -> new DoctorNotFoundException("Doctor not found with id - " + id ));

        doctorRepo.deleteById(id);

    }

//    @Override
//    public List<AppointmentResDto> getDocAppointments(Long id) {
//        Doctor doctor = doctorRepo.findById(id).orElseThrow(() -> new DoctorNotFoundException("Doctor not found with id - " + id ));
//        DoctorResDto doctorResDto = toDto(doctor);
//        return doctorResDto.getDocAppointments();
//    }


    private DoctorResDto toDto(Doctor doctor){
        DoctorResDto doctorResDto = new DoctorResDto();

        doctorResDto.setId(doctor.getId());
        doctorResDto.setName(doctor.getName());
        doctorResDto.setEmail(doctor.getEmail());
        doctorResDto.setSpecialization(doctor.getSpecialization());
        //doctorResDto.setDocAppointments(doctor.getDocAppointments());

        return doctorResDto;

    }

    private Doctor toEntity(DoctorResDto doctorResDto){

        Doctor doctor = new Doctor();

        doctor.setId(doctorResDto.getId());
        doctor.setName(doctorResDto.getName());
        doctor.setEmail(doctorResDto.getEmail());
        doctor.setSpecialization(doctorResDto.getSpecialization());

        return doctor;
    }
}
