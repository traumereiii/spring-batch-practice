package com.safed.support.springbatchpractice.listeners.job;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.listener.JobExecutionListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class LoggingJobListener implements JobExecutionListener {

    @Override
    public void beforeJob(JobExecution jobExecution) {
        log.info("[Job 시작] [name = {}, id = {}] [{}]"
                , jobExecution.getJobInstance().getJobName(), jobExecution.getId(), jobExecution.getJobParameters());
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        log.info("[Job 종료] name = {}, id = {}", jobExecution.getJobInstance().getJobName(), jobExecution.getId());
    }

}
