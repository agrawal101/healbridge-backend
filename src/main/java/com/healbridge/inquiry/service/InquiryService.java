package com.healbridge.inquiry.service;

import com.healbridge.inquiry.dto.CreateInquiryRequestDto;
import com.healbridge.inquiry.dto.CreateInquiryResponseDto;

public interface InquiryService {

    CreateInquiryResponseDto createInquiry(CreateInquiryRequestDto request);

}
