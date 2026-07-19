package com.example.doctor.service.impl;

import com.example.doctor.entity.MedicalInsurancePolicy;
import com.example.doctor.mapper.MedicalInsurancePolicyMapper;
import com.example.doctor.service.MedicalInsurancePolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicalInsurancePolicyServiceImpl implements MedicalInsurancePolicyService {

    @Autowired
    private MedicalInsurancePolicyMapper policyMapper;

    @Override
    public void addPolicy(MedicalInsurancePolicy policy) {
        policyMapper.insert(policy);
    }

    @Override
    public MedicalInsurancePolicy getPolicyById(Long id) {
        return policyMapper.selectById(id);
    }

    @Override
    public List<MedicalInsurancePolicy> getAllPolicies() {
        return policyMapper.selectAll();
    }

    @Override
    public void updatePolicy(MedicalInsurancePolicy policy) {
        policyMapper.update(policy);
    }

    @Override
    public void deletePolicy(Long id) {
        policyMapper.deleteById(id);
    }
}