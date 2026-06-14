package com.ts.service;

import com.ts.dto.CompanyRequestDto;
import com.ts.dto.CompanyResponseDto;

import java.util.List;

public interface CompanyService {

    CompanyResponseDto createCompany(CompanyRequestDto request);

    CompanyResponseDto getCompany(Long companyId);

    List<CompanyResponseDto> getAllCompanies();

    CompanyResponseDto updateCompany(Long companyId, CompanyRequestDto request);

    void deleteCompany(Long companyId);
}
