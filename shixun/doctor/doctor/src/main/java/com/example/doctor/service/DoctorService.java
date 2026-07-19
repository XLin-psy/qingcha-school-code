package com.example.doctor.service;

import com.example.doctor.entity.Doctor;
import java.util.List;

public interface DoctorService {
    void addDoctor(Doctor doctor);
    Doctor getDoctorById(Long id);
    List<Doctor> getAllDoctors();
    void updateDoctor(Doctor doctor);
    void deleteDoctor(Long id);
}