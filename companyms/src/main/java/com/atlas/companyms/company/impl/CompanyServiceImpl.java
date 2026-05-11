package com.atlas.companyms.company.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.atlas.companyms.company.Company;
import com.atlas.companyms.company.CompanyRepository;
import com.atlas.companyms.company.CompanyService;

@Service
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository companyRepo;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepo = companyRepository;
    }

    @Override
    public List<Company> getAllCompanies() {
        return companyRepo.findAll();
    }

    @Override
    public Boolean updateCompany(Long id, Company company) {
        if (companyRepo.existsById(id)) {
            company.setId(id);
            companyRepo.save(company);
            return true;
        }
        return false;
    }

    @Override
    public Company getCompany(Long id) {
        return companyRepo.findById(id).orElse(null);
    }

    @Override
    public Boolean deleteCompany(Long id) {
        if (companyRepo.existsById(id)) {
            companyRepo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public void createCompany(Company company) {
        company.setId(null);
        companyRepo.save(company);
    }

    
}
