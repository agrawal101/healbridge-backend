package com.healbridge.workflow.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "workflow_stages")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WorkflowStage {

    @Id
    private UUID id;

    private String stage_key;
    private String stage_name;

    private Integer stage_order;
}