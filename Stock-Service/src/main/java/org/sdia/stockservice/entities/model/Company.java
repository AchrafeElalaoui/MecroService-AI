package org.sdia.stockservice.entities.model;


import jakarta.persistence.*;
import lombok.*;
import org.sdia.stockservice.entities.enums.CompanyDomain;

import java.util.Date;


@Getter
@Setter

public class Company {
    private Long id;
    private String name;
    private Date ipoDate;
    private double currentPrice;
    @Enumerated(EnumType.STRING)
    private CompanyDomain domain;
}
