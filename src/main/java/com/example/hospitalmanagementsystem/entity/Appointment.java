package com.example.hospitalmanagementsystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "appointments")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;
    private Long doctorId;
    private LocalDate appointmentDate;
    private String status;

//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public Long getPatientId() { return patientId; }
//    public void setPatientId(Long patientId) {
//        this.patientId = patientId;
//    }
//
//    public Long getDoctorId() { return doctorId; }
//    public void setDoctorId(Long doctorId) {
//        this.doctorId = doctorId;
//    }
//
//    public LocalDate getAppointmentDate() { return appointmentDate; }
//    public void setAppointmentDate(LocalDate appointmentDate) {
//        this.appointmentDate = appointmentDate;
//    }
//
//    public String getStatus() { return status; }
//    public void setStatus(String status) {
//        this.status = status;
//    }
}
