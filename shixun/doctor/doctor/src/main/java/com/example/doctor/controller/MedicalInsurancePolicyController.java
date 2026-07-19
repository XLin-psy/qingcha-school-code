package com.example.doctor.controller;

import com.example.doctor.common.Result;
import com.example.doctor.entity.MedicalInsurancePolicy;
import com.example.doctor.service.MedicalInsurancePolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
public class MedicalInsurancePolicyController {
    
    @Autowired
    private MedicalInsurancePolicyService policyService;

    @PostMapping
    public Result addPolicy(@RequestBody MedicalInsurancePolicy policy) {
        policyService.addPolicy(policy);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getPolicyById(@PathVariable Long id) {
        MedicalInsurancePolicy policy = policyService.getPolicyById(id);
        return Result.success(policy);
    }

    @GetMapping
    public Result getAllPolicies() {
        List<MedicalInsurancePolicy> policies = policyService.getAllPolicies();
        return Result.success(policies);
    }

    @PutMapping
    public Result updatePolicy(@RequestBody MedicalInsurancePolicy policy) {
        policyService.updatePolicy(policy);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result deletePolicy(@PathVariable Long id) {
        policyService.deletePolicy(id);
        return Result.success();
    }
}