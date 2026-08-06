package com.safed.support.springbatchpractice.listeners.step;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.listener.JobExecutionListener;
import org.springframework.batch.core.listener.StepExecutionListener;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class LoggingStepListener implements StepExecutionListener {

    @Override
    public void beforeStep(StepExecution stepExecution) {
        log.info("[Step 시작] name = {}, id = {}", stepExecution.getStepName(), stepExecution.getId());
    }

    @Override
    public @Nullable ExitStatus afterStep(StepExecution stepExecution) {
        log.info("[Step 종료] name = {}, id = {}", stepExecution.getStepName(), stepExecution.getId());
        return ExitStatus.COMPLETED;
    }

}
