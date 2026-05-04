package com.healbridge.inquiry.controller;

import com.healbridge.inquiry.dto.CreateInquiryRequestDto;
import com.healbridge.inquiry.dto.CreateInquiryResponseDto;
import com.healbridge.inquiry.service.InquiryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public/inquiries")
@RequiredArgsConstructor
public class InquiryController {

    private final InquiryService inquiryService;
    @PostMapping
    public ResponseEntity<CreateInquiryResponseDto> cretaeEnquiry(@RequestBody CreateInquiryRequestDto request)
    {
        return ResponseEntity.ok(inquiryService.createInquiry(request));
    }
}
