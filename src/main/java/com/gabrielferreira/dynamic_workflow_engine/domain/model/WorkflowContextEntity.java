package com.gabrielferreira.dynamic_workflow_engine.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class WorkflowContextEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String workflowInstanceId;

    @ElementCollection
    private Map<String, String> data = new HashMap<>();

    public WorkflowContextEntity(String workflowInstanceId) {
        this.workflowInstanceId = workflowInstanceId;
    }

    public void put(String key, String value) {
        this.data.put(key, value);
    }

    public String get(String key) {
        return this.data.get(key);
    }
}
