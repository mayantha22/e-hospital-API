package com.eHospital.services.Implementation;

import com.eHospital.dto.PatientReqDto;
import com.eHospital.dto.PatientResDto;
import com.eHospital.entitie.Patient;
import com.eHospital.exception.InvalidRequestException;
import com.eHospital.exception.PatientNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.eHospital.repository.PatientRepo;
import com.eHospital.services.PatientService;

import java.util.ArrayList;
import java.util.List;


@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepo patientRepo;

    public PatientServiceImpl(PatientRepo patientRepo) {
        this.patientRepo = patientRepo;
    }

//    @Override
//    public Patient createPatient(Patient patient) {
//
//        return patientRepo.save(patient);
//    }

    @Override
    public PatientResDto createPatient(PatientReqDto patientReqDto) {
        Patient patient = new Patient();
        patient.setName(patientReqDto.getName());
        patient.setAge(patientReqDto.getAge());
        patient.setDisease(patientReqDto.getDisease());

        //capture the return value of .save()
        Patient savedPatient = patientRepo.save(patient);

        PatientResDto patientResDto = new PatientResDto();

//        patientResDto.setId(savedPatient.getId());
//        patientResDto.setName(savedPatient.getName());
//        patientResDto.setAge(savedPatient.getAge());
//        patientResDto.setDisease(savedPatient.getDisease());

        return toDto(savedPatient);


    }




    @Override
    public List<PatientResDto> getAllPatients() {

         List<Patient> patientList =  patientRepo.findAll();
         List<PatientResDto> dtoList = new ArrayList<>();


         for(Patient p : patientList){
             //here we make patientResDto object
             //PatientResDto patientResDto = new PatientResDto();

             //every time loop run - object will assign values
//             patientResDto.setName(p.getName());
//             patientResDto.setAge(p.getAge());
//             patientResDto.setDisease(p.getDisease());

             //now e need to add that assigned object to list
             dtoList.add(toDto(p));
         }

         return dtoList;


    }

    @Override
    public PatientResDto getPatientById(Long id) {
        Patient patient =  patientRepo.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with id - " + id ));

  //      PatientResDto patientResDto = new PatientResDto();
//        patientResDto.setName(patient.getName());
//        patientResDto.setAge(patient.getAge());
//        patientResDto.setDisease(patient.getDisease());


        return toDto(patient);


    }


    @Override
    public void deleteById(Long id) {
        Patient patient =  patientRepo.findById(id)
                        .orElseThrow(()-> new PatientNotFoundException("Patient not found with id - " + id));
        patientRepo.deleteById(id);

    }

    @Override
    public PatientResDto updatePatient(Long id, PatientReqDto patientReqDto) {
        Patient existingPatient = patientRepo.findById(id)
                        .orElseThrow(()-> new PatientNotFoundException("Patient not found with id:" + id));

        existingPatient.setName(patientReqDto.getName());
        existingPatient.setAge(patientReqDto.getAge());
        existingPatient.setDisease(patientReqDto.getDisease());

        Patient updatedPatient = patientRepo.save(existingPatient) ;

 //       PatientResDto patientResDto = new PatientResDto();

//        patientResDto.setName(updatedPatient.getName());
//        patientResDto.setAge(updatedPatient.getAge());
//        patientResDto.setDisease(updatedPatient.getDisease());



        return toDto(updatedPatient);



    }

    @Override
    public List<PatientResDto> getPatientByDisease(String disease) {
        if(disease == null || disease.isEmpty()){
            throw new InvalidRequestException("add disease");
        }
        List<Patient> patientList = patientRepo.findAllBydisease(disease);
        List<PatientResDto> patientResDtoList = new ArrayList<>();

        for(Patient patient : patientList){
            patientResDtoList.add(toDto(patient));
        }

        return patientResDtoList;
    }

    @Override
    public Page<PatientResDto> getAllPatientsByPage(int page, int size , String sortBy , String direction) {

        Sort sort;
        
        if(direction.equals("asc")  || direction.isEmpty()){
            sort = Sort.by(Sort.Direction.ASC , sortBy);}
        else {
            sort = Sort.by(Sort.Direction.DESC , sortBy);
        }

        Pageable pageable = PageRequest.of(page , size , sort);
        Page<Patient> patientPage =  patientRepo.findAll(pageable);
        return patientPage.map(this::toDto);

        /* this is what we done -
         Page<PatientResDto> patientResDtoPage = patientPage.map(Patient -> toDto(Patient));
         return patientResDtoPage;
         */

    }

    //we use private here coz this toDto method only use in this class
    private PatientResDto toDto(Patient patient){

        PatientResDto patientResDto = new PatientResDto();

        patientResDto.setId(patient.getId());
        patientResDto.setName(patient.getName());
        patientResDto.setAge(patient.getAge());
        patientResDto.setDisease(patient.getDisease());

        return patientResDto;


    };
}
