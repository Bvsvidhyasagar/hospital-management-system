package com.springBoot.tutorial.hospitalManagement;

import com.springBoot.tutorial.hospitalManagement.entity.Patient;
import com.springBoot.tutorial.hospitalManagement.entity.type.BloodGroupType;
import com.springBoot.tutorial.hospitalManagement.repository.PatientRepository;
import com.springBoot.tutorial.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Objects;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){

        List<Patient> patientList =  patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods(){

       // Patient patient = patientRepository.findByName("Sarah");


        // List<Patient> patient = patientRepository.findByNameOrEmail("Sarah","venkat@gmail.com");


        //List<Patient> patient = patientRepository.findByNameContaining('a');

        //List<Patient> patient = patientRepository.findByBloodGroup("O+");

        //List<Patient> patient = patientRepository.findPatientsByBloodGroup(BloodGroupType.O_POSITIVE);

        //List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();

        //List<Patient> allPatients = patientRepository.selectAllPatients();

        Page<Patient> patientList = patientRepository.selectAllPatients(PageRequest.of(1 ,3));
        for(Patient patient:patientList){
            System.out.println(patient);
        }

    }

}
