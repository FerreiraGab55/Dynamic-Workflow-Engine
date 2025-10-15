package com.gabrielferreira.dynamic_workflow_engine.domain.repository;

import com.gabrielferreira.dynamic_workflow_engine.core.WorkflowContext;
import com.gabrielferreira.dynamic_workflow_engine.domain.model.WorkflowContextEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkflowContextRepository extends JpaRepository<WorkflowContextEntity, Long> {
    Optional<WorkflowContextEntity> findByWorkflowInstanceId(String worflowInstanceId);
}
