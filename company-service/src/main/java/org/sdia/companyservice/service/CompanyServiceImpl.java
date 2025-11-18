package org.sdia.companyservice.service;

import lombok.RequiredArgsConstructor;
import org.sdia.companyservice.dtos.CompanyRequest;
import org.sdia.companyservice.dtos.CompanyResponse;
import org.sdia.companyservice.entities.Company;
import org.sdia.companyservice.enums.CompanyDomain;
import org.sdia.companyservice.mappers.CompanyMapper;
import org.sdia.companyservice.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    @Override
    public CompanyResponse addCompany(CompanyRequest companyRequest) {
        Company company=companyMapper.toEntity(companyRequest);
        companyRepository.save(company);
        return companyMapper.toResponse(company);
    }

    @Override
    public CompanyResponse updateCurrentPrice(Long companyId, double newPrice) {
        Company company =companyRepository.getCompanyById(companyId);
        if(company!=null){
            company.setCurrentPrice(newPrice);
            companyRepository.save(company);
            return companyMapper.toResponse(company);
        }else {
            System.out.println("Company not found");
        }
        return null;
    }

    @Override
    public void deleteCompany(Long companyId) {
        Company company =companyRepository.getCompanyById(companyId);
        if(company!=null){
            companyRepository.delete(company);
        }else {
            System.out.println("Company not found");
        }
    }

    @Override
    public List<CompanyResponse> getAllCompanies() {
        return companyRepository.findAll()
                .stream()
                .map(companyMapper::toResponse)
                .toList();
    }

    @Override
    public CompanyResponse getCompanyById(Long companyId) {
        Company company =companyRepository.getCompanyById(companyId);
        if(company!=null){
            return companyMapper.toResponse(company);
        }else {
            System.out.println("Company not found");
        }
        return null;
    }

    @Override
    public List<CompanyResponse> getCompaniesByDomain(CompanyDomain domain) {
        return companyRepository.getByDomain(domain)
                .stream()
                .map(companyMapper::toResponse)
                .toList();
    }
}
