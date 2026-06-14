package com.ts.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CompanyResponseDto {
    private Long companyId;

    private String companyCode;

    private String companyName;

    private String timezone;

    private String country;

    private String currency;

    private Boolean active;
}
