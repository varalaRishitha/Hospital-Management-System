package com.example.hospitalmanagementsystem.controller;

import com.example.hospitalmanagementsystem.dto.PatientDTO;
import com.example.hospitalmanagementsystem.dto.PatientRequestDTO;
import com.example.hospitalmanagementsystem.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    public PatientDTO addPatient(@RequestBody PatientRequestDTO dto) {
        return service.addPatient(dto);
    }

    @GetMapping
    public List<PatientDTO> getAllPatients() {
        return service.getAllPatients();
    }

    @GetMapping("/{id}")
    public PatientDTO getPatient(@PathVariable Long id) {
        return service.getPatientById(id);
    }

    // PUT
    @PutMapping("/{id}")
    public PatientDTO updatePatient(
            @PathVariable Long id,
            @RequestBody PatientRequestDTO dto) {
        return service.updatePatient(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id) {
        service.deletePatient(id);
        return "Patient deleted successfully";
    }

}
