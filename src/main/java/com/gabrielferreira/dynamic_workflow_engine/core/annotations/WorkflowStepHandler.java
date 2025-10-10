package com.gabrielferreira.dynamic_workflow_engine.core.annotations;

import org.springframework.stereotype.Component;
import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component
public @interface WorkflowStepHandler {
    String workflow();
    int order();
}
