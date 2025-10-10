package com.gabrielferreira.dynamic_workflow_engine.core.discovery;

import com.gabrielferreira.dynamic_workflow_engine.core.WorkflowStep;
import com.gabrielferreira.dynamic_workflow_engine.core.annotations.WorkflowStepHandler;
import org.reflections.Reflections;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StepDiscoveryService {

    private static final String BASE_PACKAGE = "com.gabrielferreira.dynamic_workflow_engine.domain.steps";

    public List<WorkflowStep> discoverSteps(String workflowName) {
        Reflections reflections = new Reflections(BASE_PACKAGE);
        Set<Class<?>> stepClasses = reflections.getTypesAnnotatedWith(WorkflowStepHandler.class);

        return stepClasses.stream()
                .filter(clazz -> clazz.getAnnotation(WorkflowStepHandler.class).workflow().equals(workflowName))
                .sorted(Comparator.comparingInt(c -> c.getAnnotation(WorkflowStepHandler.class).order()))
                .map(this::instantiateStep)
                .collect(Collectors.toList());
    }

    private WorkflowStep instantiateStep(Class<?> clazz) {
        try {
            return (WorkflowStep) clazz.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao instanciar step: " + clazz.getName(), e);
        }
    }
}
