package com.example.doctor.service;

import com.example.doctor.entity.PharmaceuticalCompany;
import java.util.List;

public interface PharmaceuticalCompanyService {
    void addCompany(PharmaceuticalCompany company);
    PharmaceuticalCompany getCompanyById(Long id);
    List<PharmaceuticalCompany> getAllCompanies();
    void updateCompany(PharmaceuticalCompany company);
    void deleteCompany(Long id);
}