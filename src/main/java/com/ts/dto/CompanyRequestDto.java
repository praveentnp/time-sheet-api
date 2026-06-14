package com.ts.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CompanyRequestDto {
    @NotBlank
    private String companyCode;

    @NotBlank
    private String companyName;

    private String timezone;

    private String country;

    private String currency;
}
