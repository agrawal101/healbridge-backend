package com.healbridge.workflow.repository;

import com.healbridge.workflow.entity.WorkflowStage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface WorkflowStageRepository extends JpaRepository<WorkflowStage, UUID> {

    Optional<WorkflowStage> findFirstByOrderByStageOrderAsc();
}
