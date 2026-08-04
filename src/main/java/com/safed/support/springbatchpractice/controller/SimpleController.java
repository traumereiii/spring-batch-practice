package com.safed.support.springbatchpractice.controller;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.InvalidJobParametersException;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.launch.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.batch.core.launch.JobRestartException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@Slf4j
@RequiredArgsConstructor
@RestController
public class SimpleController {


    private final JobOperator jobOperator;
    private final Job job;

    @PostMapping("/execute")
    public void execute(@RequestBody ExecuteDto executeDto) throws JobInstanceAlreadyCompleteException, InvalidJobParametersException, JobExecutionAlreadyRunningException, JobRestartException {
      log.info("execute: {}", executeDto);

        JobParameters jobParameters = new JobParametersBuilder()
                .addLocalDate("localDate", executeDto.localDate())
                .addString("value", executeDto.value())
                .toJobParameters();

        jobOperator.start(job, jobParameters);
    }

    public record ExecuteDto(
            String value,
            LocalDate localDate
    ) {}
}

