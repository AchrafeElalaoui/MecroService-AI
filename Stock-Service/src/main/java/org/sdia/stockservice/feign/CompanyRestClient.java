package org.sdia.stockservice.feign;

import org.sdia.stockservice.entities.model.Company;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "customer-service")
public interface CompanyRestClient {
    @GetMapping("/api/companies/{id}")
    Company getCustomerById(@PathVariable("id") Long id);

    @GetMapping("/api/companies")
    List<Company> getCustomers();
}
