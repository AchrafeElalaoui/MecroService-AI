package org.sdia.stockservice.services;

import lombok.RequiredArgsConstructor;

import org.sdia.stockservice.dto.CompanyPriceUpdateRequest;
import org.sdia.stockservice.entities.StockMarket;
import org.sdia.stockservice.entities.model.Company;
import org.sdia.stockservice.feign.CompanyRestClient;
import org.sdia.stockservice.repository.StockMarketRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class StockMarketServiceImpl implements StockMarketService {

    private final StockMarketRepository stockMarketRepository;
    private final CompanyRestClient companyRestClient;

    @Override
    public StockMarket addCotation(StockMarket stockMarket) {
        return stockMarketRepository.save(stockMarket);
    }

    @Override
    public void deleteCotation(Long id) {
        if (!stockMarketRepository.existsById(id)) {
            throw new RuntimeException("Cotation introuvable avec id = " + id);
        }
        stockMarketRepository.deleteById(id);
    }

    @Override
    public Company updateCurrentPriceFromLastCotation(Long companyId) {
        StockMarket lastCotation = stockMarketRepository
                .findTopByCompanyIdOrderByStockDateDesc(companyId);

        double newPrice = lastCotation.getCloseValue();

        CompanyPriceUpdateRequest request = new CompanyPriceUpdateRequest(newPrice);


        return companyRestClient.updateCompanyPrice(companyId, request);
    }

    @Override
    public List<StockMarket> getAllCotations() {
        return stockMarketRepository.findAll();
    }

    @Override
    public StockMarket getCotationById(Long id) {
        return stockMarketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cotation introuvable avec id = " + id));
    }
}

