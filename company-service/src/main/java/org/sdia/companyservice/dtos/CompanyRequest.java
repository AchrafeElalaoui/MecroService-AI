package org.sdia.companyservice.entities.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import org.sdia.companyservice.entities.enums.CompanyDomain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

public record CompanyRequest(
        @NotBlank
        @Size(min = 2, max = 150)
        String name,
        @NotNull
        CompanyDomain domain,
        @NotNull
        @PastOrPresent
        @JsonFormat(pattern = "yyyy-MM-dd")
        Date ipoDate,
        @NotNull
        double currentPrice
) {
}
