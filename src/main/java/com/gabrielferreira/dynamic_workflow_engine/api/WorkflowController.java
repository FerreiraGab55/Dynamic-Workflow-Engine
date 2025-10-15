package com.gabrielferreira.dynamic_workflow_engine.api;

import com.gabrielferreira.dynamic_workflow_engine.core.WorkflowContext;
import com.gabrielferreira.dynamic_workflow_engine.core.WorkflowEngine;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WorkflowController {

    private final WorkflowEngine engine;

    public WorkflowController(WorkflowEngine engine) {
        this.engine = engine;
    }

    @GetMapping("/run/{step}")
    public String runWorkflow(@PathVariable String step) {
        String workflowInstanceIdGenerated = engine.startWorkflow(step);
        return "100% Executed the id "+ workflowInstanceIdGenerated +"!";
    }
}
