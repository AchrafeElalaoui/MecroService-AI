
package org.sdia.stockservice.tools;

import org.sdia.stockservice.dto.CompanyPriceUpdateRequest;
import org.sdia.stockservice.dto.StockMarketResponse;
import org.sdia.stockservice.entities.StockMarket;
import org.sdia.stockservice.entities.model.Company;
import org.sdia.stockservice.feign.CompanyRestClient;
import org.sdia.stockservice.mappers.StockMarketMapper;
import org.sdia.stockservice.repository.StockMarketRepository;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class StockTools {

    private final StockMarketRepository stockMarketRepository;
    private final StockMarketMapper stockMarketMapper;
    private final CompanyRestClient companyRestClient;

    public StockTools(StockMarketRepository stockMarketRepository, StockMarketMapper stockMarketMapper, CompanyRestClient companyRestClient) {
        this.stockMarketRepository = stockMarketRepository;

        this.stockMarketMapper = stockMarketMapper;
        this.companyRestClient = companyRestClient;
    }

    @McpTool(
            name = "get_last_cotation",
            description = "Get the last cotation (close price) for a given company"
    )
    public StockMarketResponse getLastCotation(
            @McpArg(description = "Company ID", required = true)
            Long companyId) {

        var cotation = stockMarketRepository
                .findTopByCompanyIdOrderByStockDateDesc(companyId);

        return stockMarketMapper.toResponse(cotation);
    }

    @McpTool(
            name = "update_company_price_from_last_cotation",
            description = "Compute the last close price for a company, update its current price via Feign, and return the updated company."
    )
    public StockMarketResponse updateCompanyPriceFromLastCotation(
            @McpArg(description = "ID of the company to update", required = true)
            Long companyId) {

        // 1) Fetch last cotation
        StockMarket last = stockMarketRepository
                .findTopByCompanyIdOrderByStockDateDesc(companyId);

        double newPrice = last.getCloseValue();

        // 2) Build Feign request
        CompanyPriceUpdateRequest request = new CompanyPriceUpdateRequest(newPrice);

        // 3) Send update request to company-service via Feign
        Company updatedCompany = companyRestClient.updateCompanyPrice(companyId, request);

        // 4) Convert returned model into CompanyDto (for MCP)
        return stockMarketMapper.toResponse(last);
    }


}

