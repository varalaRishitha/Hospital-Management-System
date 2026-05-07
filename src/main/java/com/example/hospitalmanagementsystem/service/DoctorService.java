package com.example.hospitalmanagementsystem.service;

import com.example.hospitalmanagementsystem.entity.Doctor;
import java.util.List;

public interface DoctorService{
    Doctor addDoctor(Doctor doctor);
    List<Doctor> getAllDoctors();
}