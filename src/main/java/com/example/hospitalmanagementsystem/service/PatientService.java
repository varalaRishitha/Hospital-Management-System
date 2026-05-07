package com.example.hospitalmanagementsystem.service;


import com.example.hospitalmanagementsystem.dto.PatientDTO;
import com.example.hospitalmanagementsystem.dto.PatientRequestDTO;
import java.util.List;

public interface PatientService {
    PatientDTO addPatient(PatientRequestDTO dto);
    List<PatientDTO> getAllPatients();
    PatientDTO getPatientById(Long id);                // GET by ID
    PatientDTO updatePatient(Long id, PatientRequestDTO dto); // PUT
    void deletePatient(Long id);
}
