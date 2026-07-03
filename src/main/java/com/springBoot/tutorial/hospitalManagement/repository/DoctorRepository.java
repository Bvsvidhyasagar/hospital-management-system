package com.springBoot.tutorial.hospitalManagement.repository;

import com.springBoot.tutorial.hospitalManagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}