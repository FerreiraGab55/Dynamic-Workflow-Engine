package com.gabrielferreira.dynamic_workflow_engine.domain.model;

public class StepDefinition {
    private String name;
    private int order;

    public StepDefinition(String name, int order) {
        this.name = name;
        this.order = order;
    }

    public String getName() {
        return name;
    }

    public int getOrder() {
        return order;
    }

}
