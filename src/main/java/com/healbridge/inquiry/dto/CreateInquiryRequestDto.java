package com.healbridge.inquiry.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateInquiryRequestDto {

    @NotBlank
    private String patientName;

    @NotBlank
    private String email;

    @NotBlank
    private String phone;

    @NotBlank
    private String country;

    @NotBlank
    private String medicalNeed;

    // Optional fields
    private String language;
    private String symptoms;
    private String diagnosis;
    private String preferredCity;
    private String preferredHospital;
    private BigDecimal budgetRange;
}
