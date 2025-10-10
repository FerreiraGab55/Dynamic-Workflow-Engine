package com.gabrielferreira.dynamic_workflow_engine.core;

import com.gabrielferreira.dynamic_workflow_engine.core.discovery.StepDiscoveryService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WorkflowEngine {

    private final StepDiscoveryService discoveryService;

    public WorkflowEngine(StepDiscoveryService discoveryService) {
        this.discoveryService = discoveryService;
    }

    public void execute(String workflowName, WorkflowContext context) {
        System.out.println("Executando workflow: " + workflowName);
        List<WorkflowStep> steps = discoveryService.discoverSteps(workflowName);

        for (WorkflowStep step : steps) {
            System.out.println("Executando step: " + step.getClass().getSimpleName());
            step.execute(context);
        }
        System.out.println("Workflow finalizado!");
    }
}
