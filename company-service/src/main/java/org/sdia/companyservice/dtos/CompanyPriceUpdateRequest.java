package org.sdia.companyservice.dtos;

import jakarta.validation.constraints.NotNull;

public record CompanyPriceUpdateRequest(
        @NotNull
        double currentPrice
) {}
