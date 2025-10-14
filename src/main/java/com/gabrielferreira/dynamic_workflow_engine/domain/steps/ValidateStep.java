package com.gabrielferreira.dynamic_workflow_engine.domain.steps;

import com.gabrielferreira.dynamic_workflow_engine.core.WorkflowStep;
import com.gabrielferreira.dynamic_workflow_engine.core.annotations.WorkflowStepHandler;

@WorkflowStepHandler(name = "ValidateStep", order = 1)
public class ValidateStep implements WorkflowStep {

    @Override
    public void execute() {
        System.out.println("Data Validate Logic imp!");
    }
}
