package com.springBoot.tutorial.hospitalManagement.repository;

import com.springBoot.tutorial.hospitalManagement.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}