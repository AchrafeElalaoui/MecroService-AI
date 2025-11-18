package org.sdia.stockservice.feign;

import org.sdia.stockservice.dto.CompanyPriceUpdateRequest;

import org.sdia.stockservice.entities.model.Company;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "company-service")
public interface CompanyRestClient {
    @GetMapping("/api/companies/{id}")
    Company getCustomerById(@PathVariable("id") Long id);

    @GetMapping("/api/companies")
    List<Company> getCustomers();

    @PutMapping("/api/companies/{id}")
    Company updateCompanyPrice(@PathVariable("id") Long id,
                                       @RequestBody CompanyPriceUpdateRequest request);
}
