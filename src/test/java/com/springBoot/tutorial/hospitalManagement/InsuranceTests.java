package com.springBoot.tutorial.hospitalManagement;

import com.springBoot.tutorial.hospitalManagement.entity.Appointment;
import com.springBoot.tutorial.hospitalManagement.entity.Insurance;
import com.springBoot.tutorial.hospitalManagement.entity.Patient;
import com.springBoot.tutorial.hospitalManagement.service.AppointmentService;
import com.springBoot.tutorial.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTests {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private InsuranceService insuranceService;

    @Test
    public void testInsurance(){
        Insurance insurance = Insurance.builder().policyNumber("SBI 143").provider("SBI")
                .validUntil(LocalDate.of(2030,12,12))
                .build();

        Patient patient =  insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);

        var removedInsurance = insuranceService.disassociateInsuranceFromPatient(1L);
    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026,11,1,14,0))
                .reason("cancer").build();

        var newAppointment = appointmentService.createNewAppointment(appointment,1L,2L);

        System.out.println(newAppointment);

        var updatedAppointment = appointmentService.reAssignAppointmentService(newAppointment.getId(), 3L);

        System.out.println(updatedAppointment);
    }
}
