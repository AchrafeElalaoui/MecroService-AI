package org.sdia.companyservice;

import org.sdia.companyservice.entities.Company;
import org.sdia.companyservice.enums.CompanyDomain;
import org.sdia.companyservice.repository.CompanyRepository;
import org.sdia.companyservice.service.CompanyService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;

@SpringBootApplication
public class CompanyServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CompanyServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(CompanyRepository companyRepository) {
        return args -> {
            Company c1 = Company.builder()
                    .name("Techify")
                    .domain(CompanyDomain.IT)
                    .ipoDate(new Date())
                    .currentPrice(120.50)
                    .build();

            Company c2 = Company.builder()
                    .name("HealthPlus AI")
                    .domain(CompanyDomain.AI)
                    .ipoDate(new Date())
                    .currentPrice(89.99)
                    .build();

            Company c3 = Company.builder()
                    .name("SecureBank")
                    .domain(CompanyDomain.BANKING)
                    .ipoDate(new Date())
                    .currentPrice(305.10)
                    .build();

            companyRepository.saveAll(List.of(c1, c2, c3));
        };
    }

}
