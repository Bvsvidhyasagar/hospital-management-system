package com.springBoot.tutorial.hospitalManagement.repository;

import com.springBoot.tutorial.hospitalManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}