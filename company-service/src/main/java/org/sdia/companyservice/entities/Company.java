package org.sdia.companyservice.entities;


import jakarta.persistence.*;
import lombok.*;
import org.sdia.companyservice.enums.CompanyDomain;

import java.util.Date;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Date ipoDate;
    private double currentPrice;
    @Enumerated(EnumType.STRING)
    private CompanyDomain domain;
}
