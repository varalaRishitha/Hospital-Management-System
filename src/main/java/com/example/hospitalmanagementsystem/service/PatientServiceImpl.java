package com.example.hospitalmanagementsystem.service;


import com.example.hospitalmanagementsystem.dto.PatientDTO;
import com.example.hospitalmanagementsystem.dto.PatientRequestDTO;
import com.example.hospitalmanagementsystem.entity.Patient;
import com.example.hospitalmanagementsystem.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class PatientServiceImpl implements PatientService {

    private final PatientRepository repo;

    public PatientServiceImpl(PatientRepository repo) {
        this.repo = repo;
    }

    // POST
    public PatientDTO addPatient(PatientRequestDTO dto) {
        Patient p = new Patient();
        p.setName(dto.name);
        p.setAge(dto.age);
        p.setGender(dto.gender);
        p.setContactNumber(dto.contactNumber);

        return mapToDTO(repo.save(p));
    }

    // GET ALL
    public List<PatientDTO> getAllPatients() {
        return repo.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // GET BY ID
    public PatientDTO getPatientById(Long id) {
        Patient p = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return mapToDTO(p);
    }

    // PUT
    public PatientDTO updatePatient(Long id, PatientRequestDTO dto) {
        Patient p = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        p.setName(dto.name);
        p.setAge(dto.age);
        p.setGender(dto.gender);
        p.setContactNumber(dto.contactNumber);

        return mapToDTO(repo.save(p));
    }

    // DELETE
    public void deletePatient(Long id) {
        repo.deleteById(id);
    }

    private PatientDTO mapToDTO(Patient p) {
        PatientDTO d = new PatientDTO();
        d.id = p.getId();
        d.name = p.getName();
        d.age = p.getAge();
        d.gender = p.getGender();
        d.contactNumber = p.getContactNumber();
        return d;
    }
}