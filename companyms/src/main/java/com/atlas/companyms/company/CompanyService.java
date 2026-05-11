package com.atlas.companyms.company;

import java.util.List;

public interface CompanyService {
    List<Company> getAllCompanies();
    Company getCompany(Long id);
    Boolean updateCompany(Long id, Company company);
    Boolean deleteCompany(Long id);
    void createCompany(Company company);
}
