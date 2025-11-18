package org.sdia.companyservice.service;

import org.sdia.companyservice.dtos.CompanyRequest;
import org.sdia.companyservice.dtos.CompanyResponse;
import org.sdia.companyservice.entities.Company;
import org.sdia.companyservice.enums.CompanyDomain;

import java.util.List;

public interface CompanyService {
    CompanyResponse addCompany(CompanyRequest companyRequest);
    CompanyResponse updateCurrentPrice(Long companyId, double newPrice);
    void deleteCompany(Long companyId);
    List<CompanyResponse> getAllCompanies();
    CompanyResponse getCompanyById(Long companyId);
    List<CompanyResponse> getCompaniesByDomain(CompanyDomain domain);
}
