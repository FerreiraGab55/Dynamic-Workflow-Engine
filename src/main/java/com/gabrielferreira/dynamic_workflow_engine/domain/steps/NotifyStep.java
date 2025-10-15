package com.gabrielferreira.dynamic_workflow_engine.domain.steps;

import com.gabrielferreira.dynamic_workflow_engine.core.WorkflowContext;
import com.gabrielferreira.dynamic_workflow_engine.core.WorkflowStep;
import com.gabrielferreira.dynamic_workflow_engine.core.annotations.WorkflowStepHandler;

@WorkflowStepHandler(name = "NotifyStep", order = 3)
public class NotifyStep implements WorkflowStep {

    @Override
    public void execute(WorkflowContext context) {
        System.out.println(context.getWorkflowInstanceId());
    }
}
