package com.example.hospitalmanagementsystem.service;

import com.example.hospitalmanagementsystem.dto.AppointmentDTO;
import com.example.hospitalmanagementsystem.dto.AppointmentRequestDTO;

import java.util.List;

public interface AppointmentService {
    AppointmentDTO book(AppointmentRequestDTO dto);
    List<AppointmentDTO> getAll();
    AppointmentDTO getById(Long id);
    AppointmentDTO update(Long id, AppointmentRequestDTO dto);
    void delete(Long id);
}