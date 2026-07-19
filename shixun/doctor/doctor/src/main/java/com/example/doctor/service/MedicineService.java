package com.example.doctor.service;

import com.example.doctor.entity.Medicine;
import java.util.List;

public interface MedicineService {
    void addMedicine(Medicine medicine);
    Medicine getMedicineById(Long id);
    List<Medicine> getAllMedicines();
    void updateMedicine(Medicine medicine);
    void deleteMedicine(Long id);
}