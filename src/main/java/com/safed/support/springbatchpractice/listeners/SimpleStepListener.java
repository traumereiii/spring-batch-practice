package com.safed.support.springbatchpractice.listeners;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.listener.StepExecutionListener;
import org.springframework.batch.core.step.StepExecution;

@Slf4j
public class SimpleStepListener implements StepExecutionListener {

    @Override
    public void beforeStep(StepExecution stepExecution) {
        log.info("beforeStep: parameters = [{}]", stepExecution.getJobParameters());
        stepExecution.getExecutionContext().put("total", 0);
        stepExecution.getExecutionContext().put("read", 0);
        stepExecution.getExecutionContext().put("process", 0);
        stepExecution.getExecutionContext().put("write", 0);
    }

    @Override
    public @Nullable ExitStatus afterStep(StepExecution stepExecution) {
        log.info("afterStep: parmeters = [{}]", stepExecution.getJobParameters());

        return ExitStatus.COMPLETED;
    }

}
