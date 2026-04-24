package com.eHospital.entitie;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String specialization;

    @OneToMany(mappedBy = "doctor")
    @JsonIgnore
    private List<Appointment> docAppointments;

    public Doctor(String name, String email, String specialization ){
        this.name = name;
        this.email = email;
        this.specialization = specialization;
    }


    public Doctor(){};

}
