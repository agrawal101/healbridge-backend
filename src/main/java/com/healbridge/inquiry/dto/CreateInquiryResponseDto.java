package com.healbridge.inquiry.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class CreateInquiryResponseDto {
    private UUID inquiryId;
    private String message;

}
