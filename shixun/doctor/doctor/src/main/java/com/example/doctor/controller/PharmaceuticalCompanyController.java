package com.example.doctor.controller;

import com.example.doctor.common.Result;
import com.example.doctor.entity.PharmaceuticalCompany;
import com.example.doctor.service.PharmaceuticalCompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class PharmaceuticalCompanyController {
    
    @Autowired
    private PharmaceuticalCompanyService companyService;

    @PostMapping
    public Result addCompany(@RequestBody PharmaceuticalCompany company) {
        companyService.addCompany(company);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getCompanyById(@PathVariable Long id) {
        PharmaceuticalCompany company = companyService.getCompanyById(id);
        return Result.success(company);
    }

    @GetMapping
    public Result getAllCompanies() {
        List<PharmaceuticalCompany> companies = companyService.getAllCompanies();
        return Result.success(companies);
    }

    @PutMapping
    public Result updateCompany(@RequestBody PharmaceuticalCompany company) {
        companyService.updateCompany(company);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result deleteCompany(@PathVariable Long id) {
        companyService.deleteCompany(id);
        return Result.success();
    }
}