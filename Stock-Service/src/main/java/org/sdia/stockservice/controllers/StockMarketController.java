package org.sdia.stockservice.controllers;

import lombok.RequiredArgsConstructor;
import org.sdia.stockservice.dto.StockMarketRequest;
import org.sdia.stockservice.dto.StockMarketResponse;
import org.sdia.stockservice.entities.StockMarket;
import org.sdia.stockservice.entities.model.Company;
import org.sdia.stockservice.mappers.StockMarketMapper;
import org.sdia.stockservice.services.StockMarketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/stocks")
@CrossOrigin("*")
public class StockMarketController {

    private final StockMarketService stockMarketService;


    @PostMapping
    public ResponseEntity<StockMarketResponse> addCotation(@RequestBody StockMarketRequest request) {

        StockMarket entity = StockMarketMapper.toEntity(request);
        StockMarket saved = stockMarketService.addCotation(entity);

        return ResponseEntity.ok(StockMarketMapper.toResponse(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCotation(@PathVariable Long id) {
        stockMarketService.deleteCotation(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/update-company-price/{companyId}")
    public ResponseEntity<Company> updateCompanyPrice(@PathVariable Long companyId) {
        return ResponseEntity.ok(stockMarketService.updateCurrentPriceFromLastCotation(companyId));
    }



    @GetMapping
    public ResponseEntity<List<StockMarketResponse>> getAllCotations() {

        List<StockMarketResponse> list = stockMarketService.getAllCotations()
                .stream()
                .map(StockMarketMapper::toResponse)
                .toList();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockMarketResponse> getCotation(@PathVariable Long id) {

        StockMarket cotation = stockMarketService.getCotationById(id);
        return ResponseEntity.ok(StockMarketMapper.toResponse(cotation));
    }
}

