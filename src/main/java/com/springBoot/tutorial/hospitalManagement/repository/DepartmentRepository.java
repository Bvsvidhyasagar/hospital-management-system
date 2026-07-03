package com.springBoot.tutorial.hospitalManagement.repository;

import com.springBoot.tutorial.hospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}