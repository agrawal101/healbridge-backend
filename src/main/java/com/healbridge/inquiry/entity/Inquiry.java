package com.healbridge.inquiry.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

    @Entity
    @Table(name = "inquiries")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class Inquiry {

        @Id
        @GeneratedValue
        private UUID id;
        @Column(name = "hospital_id")
        private UUID hospitalId;
        @Column(name = "patient_name")
        private String patientName;
        private String email;
        private String phone;
        private String country;
        private String language;
        @Column(name = "medical_need")
        private String medicalNeed;
        private String source;
        private String status;
        @Column(name = "assigned_to")
        private UUID assignedTo;
        @Column(name = "created_at", insertable = false, updatable = false)
        private OffsetDateTime createdAt;
        @Column(name = "updated_at", insertable = false, updatable = false)
        private OffsetDateTime updatedAt;
        @Column(name = "stage_changed_at", insertable = false, updatable = false)
        private OffsetDateTime stage_changed_at;
        @Column(name = "preferred_city")
        private String preferredCity;
        @Column(name = "preferred_hospital")
        private String preferredHospital;
        private String symptoms;
        private String diagnosis;
        private BigDecimal budgetRange;
        @Column(name="current_stage_id")
        private UUID currentStageId;
        @Column(name = "report_url")
        private String report_url;
    }
