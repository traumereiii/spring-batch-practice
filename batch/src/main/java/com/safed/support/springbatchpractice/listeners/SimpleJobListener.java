package com.safed.support.springbatchpractice.listeners;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.listener.JobExecutionListener;

@Slf4j
public class SimpleJobListener implements JobExecutionListener {

    @Override
    public void beforeJob(JobExecution jobExecution) {

        log.info("beforeJob");

    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        log.info("afterJob");
    }
}
