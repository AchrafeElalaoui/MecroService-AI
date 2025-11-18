package org.sdia.companyservice.mappers;

import org.sdia.companyservice.dtos.CompanyRequest;
import org.sdia.companyservice.dtos.CompanyResponse;
import org.sdia.companyservice.entities.Company;
import org.springframework.stereotype.Component;

@Component
public class CompanyMapper {

    public Company toEntity(CompanyRequest request) {
        return Company.builder()
                .name(request.name().trim())
                .domain(request.domain())
                .ipoDate(request.ipoDate())
                .currentPrice(request.currentPrice())
                .build();
    }

    public CompanyResponse toResponse(Company company) {
        return new CompanyResponse(
                company.getId(),
                company.getName(),
                company.getDomain(),
                company.getIpoDate(),
                company.getCurrentPrice()
        );
    }
}
