package org.sdia.stockservice.mappers;

import org.sdia.stockservice.dto.StockMarketRequest;
import org.sdia.stockservice.dto.StockMarketResponse;
import org.sdia.stockservice.entities.StockMarket;
import org.springframework.stereotype.Component;

@Component
public class StockMarketMapper {

    public static StockMarketResponse toResponse(StockMarket sm) {
        return new StockMarketResponse(
                sm.getId(),
                sm.getStockDate(),
                sm.getCompanyId(),
                sm.getOpenValue(),
                sm.getCloseValue(),
                sm.getVolume()
        );
    }

    public static StockMarket toEntity(StockMarketRequest request) {
        return StockMarket.builder()
                .stockDate(request.stockDate())
                .companyId(request.companyId())
                .openValue(request.openValue())
                .closeValue(request.closeValue())
                .volume(request.volume())
                .build();
    }
}

