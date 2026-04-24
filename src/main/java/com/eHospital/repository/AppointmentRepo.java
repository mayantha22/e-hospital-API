package com.eHospital.repository;

import com.eHospital.entitie.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepo extends JpaRepository<Appointment , Long> {
}
