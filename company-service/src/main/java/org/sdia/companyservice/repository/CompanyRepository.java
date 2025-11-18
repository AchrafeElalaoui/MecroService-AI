package org.sdia.companyservice.repository;

import org.sdia.companyservice.entities.Company;
import org.sdia.companyservice.enums.CompanyDomain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    Company getCompanyById(Long companyId);


    List<Company> getByDomain(CompanyDomain domain);
}
