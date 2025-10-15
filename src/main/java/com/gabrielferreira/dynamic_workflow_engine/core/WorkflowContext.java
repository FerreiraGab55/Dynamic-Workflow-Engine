package com.gabrielferreira.dynamic_workflow_engine.core;

import com.gabrielferreira.dynamic_workflow_engine.domain.model.WorkflowContextEntity;
import lombok.AllArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor
public class WorkflowContext {

    private WorkflowContextEntity entity;

    public void put(String key, String value) {
        this.entity.put(key, value);
    }

    public String get(String key) {
        return entity.get(key);
    }

    public Map<String, String> getAll() {
        return entity.getData();
    }

    public String getWorkflowInstanceId() {
        return entity.getWorkflowInstanceId();
    }
}
