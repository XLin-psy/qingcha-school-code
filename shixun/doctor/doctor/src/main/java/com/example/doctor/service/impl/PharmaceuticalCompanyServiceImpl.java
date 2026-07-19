package com.example.doctor.service.impl;

import com.example.doctor.entity.PharmaceuticalCompany;
import com.example.doctor.mapper.PharmaceuticalCompanyMapper;
import com.example.doctor.service.PharmaceuticalCompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PharmaceuticalCompanyServiceImpl implements PharmaceuticalCompanyService {

    @Autowired
    private PharmaceuticalCompanyMapper companyMapper;

    @Override
    public void addCompany(PharmaceuticalCompany company) {
        companyMapper.insert(company);
    }

    @Override
    public PharmaceuticalCompany getCompanyById(Long id) {
        return companyMapper.selectById(id);
    }

    @Override
    public List<PharmaceuticalCompany> getAllCompanies() {
        return companyMapper.selectAll();
    }

    @Override
    public void updateCompany(PharmaceuticalCompany company) {
        companyMapper.update(company);
    }

    @Override
    public void deleteCompany(Long id) {
        companyMapper.deleteById(id);
    }
}