package org.sdia.companyservice.entities.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.sdia.companyservice.entities.enums.CompanyDomain;

import java.util.Date;

public record CompanyResponse(
        Long id,
        String name,
        CompanyDomain domain,
        @JsonFormat(pattern = "yyyy-MM-dd")
        Date ipoDate,
        double currentPrice
) {
}