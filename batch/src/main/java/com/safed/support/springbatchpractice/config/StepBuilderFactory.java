package com.safed.support.springbatchpractice.config;

import com.safed.support.springbatchpractice.listeners.step.LoggingStepListener;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class StepBuilderFactory {

    private final JobRepository jobRepository;
    private final LoggingStepListener loggingStepListener;

    private StepBuilder initialize(String stepName) {
        return new StepBuilder(stepName, this.jobRepository);
    }

    public StepBuilder get(String stepName) {
        StepBuilder stepBuilder = initialize(stepName);
        stepBuilder.listener(loggingStepListener);
        return stepBuilder;
    }

}
