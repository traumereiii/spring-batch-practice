package com.safed.support.springbatchpractice.config;

import com.safed.support.springbatchpractice.listeners.job.LoggingJobListener;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class JobBuilderFactory {

    private final JobRepository jobRepository;
    private final LoggingJobListener loggingJobListener;

    private JobBuilder initialize(String jobName) {
        return new JobBuilder(jobName, this.jobRepository);
    }

    public JobBuilder get(String jobName) {
        JobBuilder jobBuilder = initialize(jobName);
        jobBuilder.listener(loggingJobListener);
        return jobBuilder;
    }

}
