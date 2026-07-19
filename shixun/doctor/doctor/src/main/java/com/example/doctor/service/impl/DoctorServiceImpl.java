package com.example.doctor.service.impl;

import com.example.doctor.entity.Doctor;
import com.example.doctor.mapper.DoctorMapper;
import com.example.doctor.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorMapper doctorMapper;

    @Override
    public void addDoctor(Doctor doctor) {
        doctorMapper.insert(doctor);
    }

    @Override
    public Doctor getDoctorById(Long id) {
        return doctorMapper.selectById(id);
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorMapper.selectAll();
    }

    @Override
    public void updateDoctor(Doctor doctor) {
        doctorMapper.update(doctor);
    }

    @Override
    public void deleteDoctor(Long id) {
        doctorMapper.deleteById(id);
    }
}