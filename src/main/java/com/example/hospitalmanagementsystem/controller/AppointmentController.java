package com.example.hospitalmanagementsystem.controller;

import com.example.hospitalmanagementsystem.dto.AppointmentDTO;
import com.example.hospitalmanagementsystem.dto.AppointmentRequestDTO;
import com.example.hospitalmanagementsystem.service.AppointmentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public AppointmentDTO book(@RequestBody AppointmentRequestDTO dto) {
        return service.book(dto);
    }

    @GetMapping
    public List<AppointmentDTO> getAll(){
        return service.getAll();
    }


    @GetMapping("/{id}")
    public AppointmentDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }


    @PutMapping("/{id}")
    public AppointmentDTO update(@PathVariable Long id, @RequestBody AppointmentRequestDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Appointment deleted";
    }
}
