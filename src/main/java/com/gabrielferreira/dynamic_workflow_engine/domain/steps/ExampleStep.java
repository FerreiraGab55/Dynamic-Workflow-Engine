package com.gabrielferreira.dynamic_workflow_engine.domain.steps;

import com.gabrielferreira.dynamic_workflow_engine.core.WorkflowContext;
import com.gabrielferreira.dynamic_workflow_engine.core.WorkflowStep;
import com.gabrielferreira.dynamic_workflow_engine.core.annotations.WorkflowStepHandler;

@WorkflowStepHandler(workflow = "exampleWorkflow", order = 1)
public class ExampleStep implements WorkflowStep {

    //@Autowired
    //private SomeService svc;

    @Override
    public void execute(WorkflowContext context) {
        System.out.println("Step executado com sucesso!");
        context.put("message", "Step executado com sucesso!");
    }
}
