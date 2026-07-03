package com.springBoot.tutorial.hospitalManagement.service;

import com.springBoot.tutorial.hospitalManagement.entity.Appointment;
import com.springBoot.tutorial.hospitalManagement.entity.Doctor;
import com.springBoot.tutorial.hospitalManagement.entity.Patient;
import com.springBoot.tutorial.hospitalManagement.repository.AppointmentRepository;
import com.springBoot.tutorial.hospitalManagement.repository.DoctorRepository;
import com.springBoot.tutorial.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId){

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        if(appointment.getId()!=null)
            throw new IllegalArgumentException("appointment should not have id");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment);

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAssignAppointmentService(Long appointmentId,Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor);

        return appointment;
    }
}
