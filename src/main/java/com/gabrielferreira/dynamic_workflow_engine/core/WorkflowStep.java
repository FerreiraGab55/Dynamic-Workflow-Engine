package com.gabrielferreira.dynamic_workflow_engine.core;

public interface WorkflowStep {
    void execute(WorkflowContext context);
}
