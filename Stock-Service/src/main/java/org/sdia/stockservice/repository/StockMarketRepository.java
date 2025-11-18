package org.sdia.stockservice.repository;

import org.sdia.stockservice.entities.StockMarket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;




@Repository
public interface StockMarketRepository extends JpaRepository<StockMarket, Long> {

     StockMarket findTopByCompanyIdOrderByStockDateDesc(Long companyId);

}

