package org.sdia.stockservice.dto;

import java.util.Date;

public record StockMarketResponse(
        Long id,
        Date stockDate,
        Long companyId,
        double openValue,
        double closeValue,
        double volume
) {}
