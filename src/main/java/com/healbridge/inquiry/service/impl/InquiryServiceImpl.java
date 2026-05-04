package com.healbridge.inquiry.service.impl;

import com.healbridge.inquiry.dto.CreateInquiryRequestDto;
import com.healbridge.inquiry.dto.CreateInquiryResponseDto;
import com.healbridge.inquiry.entity.Inquiry;
import com.healbridge.inquiry.repository.InquiryRepository;
import com.healbridge.inquiry.service.InquiryService;
import com.healbridge.workflow.entity.WorkflowStage;
import com.healbridge.workflow.repository.WorkflowStageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InquiryServiceImpl implements InquiryService {


    private final InquiryRepository inquiryRepository;
    private WorkflowStageRepository workflowStageRepository;
    WorkflowStage initialStage = workflowStageRepository
            .findFirstByOrderByStageOrderAsc()
            .orElseThrow(() -> new RuntimeException("No workflow stage configured"));


    @Override
    public CreateInquiryResponseDto createInquiry(CreateInquiryRequestDto request) {

        Inquiry inquiry = Inquiry.builder()
                .patientName(request.getPatientName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .country(request.getCountry())
                .language(request.getLanguage())
                .medicalNeed(request.getMedicalNeed())
                .source("Website")
                //.assignedTo(request.getAssignedTo())
                .symptoms(request.getSymptoms())
                .diagnosis(request.getDiagnosis())
                .preferredCity(request.getPreferredCity())
                .preferredHospital(request.getPreferredHospital())
                .budgetRange(request.getBudgetRange())
                .currentStageId(initialStage.getId())
                .build();

        Inquiry saved = inquiryRepository.save(inquiry);

        return CreateInquiryResponseDto.builder()
                .inquiryId(saved.getId())
                .message("Inquiry submitted successfully")
                .build();
    }
}
