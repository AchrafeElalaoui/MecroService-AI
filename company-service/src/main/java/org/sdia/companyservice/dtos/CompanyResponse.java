package org.sdia.companyservice.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.sdia.companyservice.enums.CompanyDomain;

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