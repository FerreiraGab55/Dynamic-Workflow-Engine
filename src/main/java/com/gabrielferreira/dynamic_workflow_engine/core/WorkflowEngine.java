package com.gabrielferreira.dynamic_workflow_engine.core;

import com.gabrielferreira.dynamic_workflow_engine.core.discovery.StepDiscoveryService;
import com.gabrielferreira.dynamic_workflow_engine.domain.model.WorkflowContextEntity;
import com.gabrielferreira.dynamic_workflow_engine.domain.repository.WorkflowContextRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class WorkflowEngine {

    private final StepDiscoveryService discoveryService;
    private final WorkflowContextRepository contextRepository;

    public WorkflowEngine(StepDiscoveryService discoveryService, WorkflowContextRepository workflowContextRepository) {
        this.discoveryService = discoveryService;
        this.contextRepository = workflowContextRepository;
    }

    public String startWorkflow(String workflowName) {
        String workflowInstanceId = UUID.randomUUID().toString();
        WorkflowContextEntity entity = new WorkflowContextEntity(workflowInstanceId);

        WorkflowContext context = new WorkflowContext(entity);

        System.out.println("Starting workflow: " + workflowName + " with instance: " + workflowInstanceId);

        List<WorkflowStep> steps = discoveryService.discoverSteps(workflowName);

        for (var step: steps) {
            System.out.println("Executing step: " + step.getClass().getSimpleName());
            step.execute(context);

            contextRepository.save(entity);
        }
        System.out.println("Workflow " + workflowInstanceId + " finished!");

        return workflowInstanceId;
    }

    @Transactional
    public void resumeWorflow(String workflowInstanceId) {
        WorkflowContextEntity entity =
                contextRepository.findByWorkflowInstanceId(workflowInstanceId)
                        .orElseThrow(() -> new RuntimeException("Workflow instance not found"));
        WorkflowContext context = new WorkflowContext(entity);
    }
}
