package com.example.doctor.service;

import com.example.doctor.entity.MedicalInsurancePolicy;
import java.util.List;

public interface MedicalInsurancePolicyService {
    void addPolicy(MedicalInsurancePolicy policy);
    MedicalInsurancePolicy getPolicyById(Long id);
    List<MedicalInsurancePolicy> getAllPolicies();
    void updatePolicy(MedicalInsurancePolicy policy);
    void deletePolicy(Long id);
}