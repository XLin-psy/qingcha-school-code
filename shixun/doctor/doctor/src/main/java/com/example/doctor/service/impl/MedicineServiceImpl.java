package com.example.doctor.service.impl;

import com.example.doctor.entity.Medicine;
import com.example.doctor.mapper.MedicineMapper;
import com.example.doctor.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicineServiceImpl implements MedicineService {

    @Autowired
    private MedicineMapper medicineMapper;

    @Override
    public void addMedicine(Medicine medicine) {
        medicineMapper.insert(medicine);
    }

    @Override
    public Medicine getMedicineById(Long id) {
        return medicineMapper.selectById(id);
    }

    @Override
    public List<Medicine> getAllMedicines() {
        return medicineMapper.selectAll();
    }

    @Override
    public void updateMedicine(Medicine medicine) {
        medicineMapper.update(medicine);
    }

    @Override
    public void deleteMedicine(Long id) {
        medicineMapper.deleteById(id);
    }
}