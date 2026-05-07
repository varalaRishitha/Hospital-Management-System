package com.example.hospitalmanagementsystem.dto;

import java.time.LocalDate;

public class AppointmentDTO{
    public Long id;
    public Long patientId;
    public Long doctorId;
    public LocalDate appointmentDate;
    public String status;
}