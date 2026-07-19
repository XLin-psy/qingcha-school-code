package com.example.doctor.service.impl;

import com.example.doctor.dto.DashboardStatsDTO;
import com.example.doctor.mapper.*;
import com.example.doctor.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private DoctorMapper doctorMapper;
    
    @Autowired
    private MedicineMapper medicineMapper;
    
    @Autowired 
    private PharmaceuticalCompanyMapper companyMapper;
    
    @Autowired
    private MedicalInsurancePolicyMapper policyMapper;

    @Override
    public DashboardStatsDTO getSystemStatistics() {
        DashboardStatsDTO stats = new DashboardStatsDTO();
        stats.setTotalDoctors(doctorMapper.countAll());
        stats.setTotalMedicines(medicineMapper.countAll());
        stats.setTotalCompanies(companyMapper.countAll());
        stats.setTotalPolicies(policyMapper.countAll());
        return stats;
    }
    }
