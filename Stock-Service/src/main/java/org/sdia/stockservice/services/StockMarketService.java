package org.sdia.stockservice.services;

import org.sdia.stockservice.entities.StockMarket;
import org.sdia.stockservice.entities.model.Company;

import java.util.List;

public interface StockMarketService {

    StockMarket addCotation(StockMarket stockMarket);

    void deleteCotation(Long id);

    Company updateCurrentPriceFromLastCotation(Long companyId);

    List<StockMarket> getAllCotations();

    StockMarket getCotationById(Long id);
}

