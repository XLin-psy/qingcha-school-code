package com.example.doctor.controller;

import com.example.doctor.common.Result;
import com.example.doctor.entity.Doctor;
import com.example.doctor.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    
    @Autowired
    private DoctorService doctorService;

    @PostMapping
    public Result addDoctor(@RequestBody Doctor doctor) {
        doctorService.addDoctor(doctor);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getDoctorById(@PathVariable Long id) {
        Doctor doctor = doctorService.getDoctorById(id);
        return Result.success(doctor);
    }

    @GetMapping
    public Result getAllDoctors() {
        List<Doctor> doctors = doctorService.getAllDoctors();
        return Result.success(doctors);
    }

    @PutMapping
    public Result updateDoctor(@RequestBody Doctor doctor) {
        doctorService.updateDoctor(doctor);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return Result.success();
    }
}