package org.sdia.stockservice.dto;

import java.util.Date;

public record StockMarketRequest(
        Date stockDate,
        Long companyId,
        double openValue,
        double closeValue,
        double volume
) {}

