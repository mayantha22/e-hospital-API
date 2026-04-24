package com.eHospital.repository;

import com.eHospital.entitie.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepo extends JpaRepository<Doctor , Long> {
}
