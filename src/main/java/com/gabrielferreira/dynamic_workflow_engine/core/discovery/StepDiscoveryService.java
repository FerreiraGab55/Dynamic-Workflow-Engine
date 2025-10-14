package com.gabrielferreira.dynamic_workflow_engine.core.discovery;

import com.gabrielferreira.dynamic_workflow_engine.core.WorkflowStep;
import com.gabrielferreira.dynamic_workflow_engine.core.annotations.WorkflowStepHandler;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StepDiscoveryService {

    private final ApplicationContext applicationContext;

    public StepDiscoveryService(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    public List<WorkflowStep> discoverSteps(String workflowName) {
        Map<String, Object> beans = applicationContext.getBeansWithAnnotation(WorkflowStepHandler.class);

        return beans.values().stream()
                .filter(b -> b.getClass().getAnnotation(WorkflowStepHandler.class).workflow().equals(workflowName))
                .sorted(Comparator.comparingInt(b -> b.getClass().getAnnotation(WorkflowStepHandler.class).order()))
                .map(b -> (WorkflowStep) b)
                .collect(Collectors.toList());
    }
}
