package org.sdia.companyservice.tools;

import org.sdia.companyservice.dtos.CompanyResponse;
import org.sdia.companyservice.enums.CompanyDomain;
import org.sdia.companyservice.mappers.CompanyMapper;
import org.sdia.companyservice.repository.CompanyRepository;
import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;


import java.util.List;

@Component
public class CompanyTools {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    public CompanyTools(CompanyRepository companyRepository,CompanyMapper companyMapper) {
        this.companyRepository = companyRepository;
        this.companyMapper = companyMapper;
    }

    @McpTool(
            name = "get_company_by_id",
            description = "Get detailed information about a company by its ID"
    )
    public CompanyResponse getCompanyById(
            @McpArg(description = "ID of the company", required = true)
            Long id) {

        return companyRepository.findById(id)
                .map(companyMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Company not found: " + id));
    }

    @McpTool(
            name = "list_companies_by_domain",
            description = "List all companies for a given domain (e.g. TECH, BANK, INDUSTRY)"
    )
    public List<CompanyResponse> listCompaniesByDomain(
            @McpArg(description = "Domain of the companies", required = true)
            CompanyDomain domain) {

        return companyRepository.getByDomain(domain)
                .stream()
                .map(companyMapper::toResponse)
                .toList();
    }
}

