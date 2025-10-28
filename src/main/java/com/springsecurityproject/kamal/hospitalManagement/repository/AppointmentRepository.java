package com.springsecurityproject.kamal.hospitalManagement.repository;

import com.springsecurityproject.kamal.hospitalManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}