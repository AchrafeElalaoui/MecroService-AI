package org.sdia.companyservice.controllers;


import lombok.RequiredArgsConstructor;
import org.sdia.companyservice.dtos.CompanyPriceUpdateRequest;
import org.sdia.companyservice.dtos.CompanyRequest;
import org.sdia.companyservice.dtos.CompanyResponse;
import org.sdia.companyservice.enums.CompanyDomain;
import org.sdia.companyservice.service.CompanyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@CrossOrigin("*")
@RequiredArgsConstructor
public class CompanyRestController {
    private final CompanyService companyService;

    @GetMapping("/{id}")
    public CompanyResponse getCompanyById(@PathVariable long id){
        return companyService.getCompanyById(id);
    }
    @PostMapping
    public CompanyResponse addCompany(@RequestBody CompanyRequest companyRequest){
        return companyService.addCompany(companyRequest);
    }
    @PutMapping("/{id}")
    public CompanyResponse updateCompanyPrice(@PathVariable long id, @RequestBody CompanyPriceUpdateRequest companyPriceUpdateRequest){
        return companyService.updateCurrentPrice(id, companyPriceUpdateRequest.currentPrice());
    }

    @GetMapping
    public List<CompanyResponse> getCompanies(@RequestParam(value = "domain", required = false) CompanyDomain domain) {
        return domain == null ? companyService.getAllCompanies() : companyService.getCompaniesByDomain(domain);
    }
    @DeleteMapping("/{id}")
    public void deleteCompany(@PathVariable long id){
        companyService.deleteCompany(id);
    }


}
