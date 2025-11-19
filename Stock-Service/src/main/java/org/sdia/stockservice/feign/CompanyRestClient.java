package org.sdia.stockservice.feign;

import org.sdia.stockservice.dto.CompanyPriceUpdateRequest;

import org.sdia.stockservice.entities.model.Company;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "company-service")
@CrossOrigin("*")
public interface CompanyRestClient {
    @PutMapping("/api/companies/{id}")
    Company updateCompanyPrice(@PathVariable("id") Long id,
                               @RequestBody CompanyPriceUpdateRequest request);
    @GetMapping("/api/companies/{id}")
    Company getCustomerById(@PathVariable("id") Long id);

    @GetMapping("/api/companies")
    List<Company> getCustomers();


}
