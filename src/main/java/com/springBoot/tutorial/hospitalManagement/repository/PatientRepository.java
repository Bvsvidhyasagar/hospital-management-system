package com.springBoot.tutorial.hospitalManagement.repository;


import com.springBoot.tutorial.hospitalManagement.entity.Patient;
import com.springBoot.tutorial.hospitalManagement.entity.type.BloodGroupType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {

    Patient findByName(String sarah);

    List<Patient> findByNameOrEmail(String sarah, String mail);


    List<Patient> findByNameContaining(char a);

    @Query("SELECT p FROM Patient p WHERE p.bloodGroup = :bloodGroup")
    List<Patient> findPatientsByBloodGroup(
            @Param("bloodGroup") BloodGroupType bloodGroup
    );

    @Query("SELECT p.bloodGroup , COUNT(p) from Patient p group by p.bloodGroup")
    List<Object[]> countEachBloodGroupType();

    @Query(value = "SELECT * FROM patient",nativeQuery = true)
    Page<Patient> selectAllPatients(Pageable pageable);

    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor")
    List<Patient> findAllPatientWithAppointment();
}
