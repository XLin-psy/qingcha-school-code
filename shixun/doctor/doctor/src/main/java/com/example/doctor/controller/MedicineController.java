package com.example.doctor.controller;

import com.example.doctor.common.Result;
import com.example.doctor.entity.Medicine;
import com.example.doctor.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicines")
public class MedicineController {
    
    @Autowired
    private MedicineService medicineService;

    @PostMapping
    public Result addMedicine(@RequestBody Medicine medicine) {
        medicineService.addMedicine(medicine);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getMedicineById(@PathVariable Long id) {
        Medicine medicine = medicineService.getMedicineById(id);
        return Result.success(medicine);
    }

    @GetMapping
    public Result getAllMedicines() {
        List<Medicine> medicines = medicineService.getAllMedicines();
        return Result.success(medicines);
    }

    @PutMapping
    public Result updateMedicine(@RequestBody Medicine medicine) {
        medicineService.updateMedicine(medicine);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return Result.success();
    }
}