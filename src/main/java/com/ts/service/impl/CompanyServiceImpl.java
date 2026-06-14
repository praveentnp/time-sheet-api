package com.ts.service.impl;

import com.ts.dto.CompanyRequestDto;
import com.ts.dto.CompanyResponseDto;
import com.ts.entity.Company;
import com.ts.repository.CompanyRepository;
import com.ts.service.CompanyService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository repository;

    @Override
    public CompanyResponseDto createCompany(CompanyRequestDto request) {

        if(repository.existsByCompanyCode(
                request.getCompanyCode())) {

            throw new RuntimeException(
                    "Company code already exists");
        }

        Company company = Company.builder()
                .companyCode(request.getCompanyCode())
                .companyName(request.getCompanyName())
                .timezone(request.getTimezone())
                .country(request.getCountry())
                .currency(request.getCurrency())
                .active(true)
                .build();

        company = repository.save(company);

        return map(company);
    }

    @Override
    public CompanyResponseDto getCompany(Long companyId) {

        Company company =
                repository.findById(companyId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Company not found"));

        return map(company);
    }

    @Override
    public List<CompanyResponseDto> getAllCompanies() {

        return repository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public CompanyResponseDto updateCompany(
            Long companyId,
            CompanyRequestDto request) {

        Company company =
                repository.findById(companyId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Company not found"));

        company.setCompanyName(
                request.getCompanyName());

        company.setTimezone(
                request.getTimezone());

        company.setCountry(
                request.getCountry());

        company.setCurrency(
                request.getCurrency());

        repository.save(company);

        return map(company);
    }

    @Override
    public void deleteCompany(Long companyId) {

        Company company =
                repository.findById(companyId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Company not found"));

        company.setActive(false);

        repository.save(company);
    }

    private CompanyResponseDto map(
            Company company) {

        return CompanyResponseDto.builder()
                .companyId(company.getCompanyId())
                .companyCode(company.getCompanyCode())
                .companyName(company.getCompanyName())
                .timezone(company.getTimezone())
                .country(company.getCountry())
                .currency(company.getCurrency())
                .active(company.getActive())
                .build();
    }
}
