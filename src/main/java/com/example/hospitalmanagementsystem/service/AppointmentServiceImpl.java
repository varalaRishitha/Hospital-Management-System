package com.example.hospitalmanagementsystem.service;

import com.example.hospitalmanagementsystem.dto.AppointmentDTO;
import com.example.hospitalmanagementsystem.dto.AppointmentRequestDTO;
import com.example.hospitalmanagementsystem.entity.Appointment;
import com.example.hospitalmanagementsystem.repository.AppointmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class

AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository repo;

    public AppointmentServiceImpl(AppointmentRepository repo) {
        this.repo = repo;
    }

    public AppointmentDTO book(AppointmentRequestDTO dto) {
        Appointment a = new Appointment();
        a.setPatientId(dto.patientId);
        a.setDoctorId(dto.doctorId);
        a.setAppointmentDate(dto.appointmentDate);
        a.setStatus("BOOKED");

        Appointment saved = repo.save(a);

        AppointmentDTO res = new AppointmentDTO();
        res.id = saved.getId();
        res.patientId = saved.getPatientId();
        res.doctorId = saved.getDoctorId();
        res.appointmentDate = saved.getAppointmentDate();
        res.status = saved.getStatus();
        return res;
    }

    public List<AppointmentDTO> getAll() {
        return repo.findAll().stream().map(a -> {
            AppointmentDTO d = new AppointmentDTO();
            d.id = a.getId();
            d.patientId = a.getPatientId();
            d.doctorId = a.getDoctorId();
            d.appointmentDate = a.getAppointmentDate();
            d.status = a.getStatus();
            return d;
        }).toList();
    }

    public AppointmentDTO getById(Long id) {
        Appointment a = repo.findById(id).orElseThrow();
        AppointmentDTO d = new AppointmentDTO();
        d.id = a.getId();
        d.patientId = a.getPatientId();
        d.doctorId = a.getDoctorId();
        d.appointmentDate = a.getAppointmentDate();
        d.status = a.getStatus();
        return d;
    }

    public AppointmentDTO update(Long id, AppointmentRequestDTO dto) {
        Appointment a = repo.findById(id).orElseThrow();
        a.setDoctorId(dto.doctorId);
        a.setPatientId(dto.patientId);
        a.setAppointmentDate(dto.appointmentDate);
        repo.save(a);
        return getById(id);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
