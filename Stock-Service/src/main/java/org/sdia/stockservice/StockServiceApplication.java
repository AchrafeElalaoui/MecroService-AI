package org.sdia.stockservice;

import org.sdia.stockservice.entities.StockMarket;
import org.sdia.stockservice.repository.StockMarketRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class StockServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(StockServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner stockMarketCommandLineRunner(StockMarketRepository stockMarketRepository) {
        return args -> {

            StockMarket s1 = StockMarket.builder()
                    .stockDate(new Date())
                    .companyId(1L)        // on met juste un id d’entreprise
                    .openValue(100.0)
                    .closeValue(110.5)
                    .volume(15000)
                    .build();

            StockMarket s2 = StockMarket.builder()
                    .stockDate(new Date())
                    .companyId(2L)
                    .openValue(200.0)
                    .closeValue(210.0)
                    .volume(20000)
                    .build();

            StockMarket s3 = StockMarket.builder()
                    .stockDate(new Date())
                    .companyId(1L)
                    .openValue(110.5)
                    .closeValue(115.0)
                    .volume(18000)
                    .build();

            stockMarketRepository.saveAll(List.of(s1, s2, s3));
        };
    }
}
