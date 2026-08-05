package com.safed.support.springbatchpractice.config;

import com.safed.support.springbatchpractice.core.SystemFailureStdoutItemWriter;
import com.safed.support.springbatchpractice.dto.SystemFailure;
import com.safed.support.springbatchpractice.dto.SystemFailureSeverity;
import com.safed.support.springbatchpractice.utils.LocalDateTimePropertyEditor;
import com.safed.support.springbatchpractice.utils.SystemFailureSeverityPropertyEditor;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.MultiResourceItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.builder.MultiResourceItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.transform.Range;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

import java.time.LocalDateTime;
import java.util.Map;


@Slf4j
@RequiredArgsConstructor
//@Configuration
public class SystemFailureBatchConfig {

    private final JobRepository jobRepository;

    @Bean
    public Job flatFileJob() {
        return new JobBuilder("flatFileJob", this.jobRepository)
                .start(flatFileStep())
                .build();
    }

    @Bean
    public Step flatFileStep() {
        return new StepBuilder("flatFileStep", this.jobRepository)
                .<SystemFailure, SystemFailure>chunk(1)
                .reader(multiSystemFailureItemReader())
                .writer(new SystemFailureStdoutItemWriter())
                .build();
    }

//    @Bean
//    @StepScope
//    public FlatFileItemReader<SystemFailure> systemFailureItemReader() {
//        return new FlatFileItemReaderBuilder<SystemFailure>()
//                .name("systemFailureItemReader")
//                .resource(new FileSystemResource("sample/sample-log.csv"))
//                .delimited()
//                .delimiter(",")
//                .names(
//                        "errorId"
//                        , "errorDateTime"
//                        , "severity"
//                        , "processId"
//                        , "errorMessage"
//                )
//                .targetType(SystemFailure.class)
//                .linesToSkip(1)
//                .customEditors(Map.of(LocalDateTime.class, new LocalDateTimePropertyEditor()))
//                .build();
//    }

    @Bean
    @StepScope
    public FlatFileItemReader<SystemFailure> systemFailureItemReader() {
        return new FlatFileItemReaderBuilder<SystemFailure>()
                .name("systemFailureItemReader")
                .resource(new FileSystemResource("sample/fixed-length.txt"))
                .fixedLength()
                .columns(new Range[]{
                        new Range(1, 7), // errorId: ERR001 + 공백 2칸
                        new Range(8, 27), // errorDateTime: 날짜시간 + 공백 2칸
                        new Range(28, 36), // severity: CRITICAL/FATAL + 패딩
                        new Range(37, 40), // processId: 1234 + 공백 2칸
                        //new Range(46, 66) // errorMessage: 메시지 + \n
                })
                .names(
                        "errorId"
                        , "errorDateTime"
                        , "severity"
                        , "processId"
                        //, "errorMessage"
                )
                .targetType(SystemFailure.class)
                .customEditors(Map.of(
                        LocalDateTime.class, new LocalDateTimePropertyEditor(),
                        SystemFailureSeverity.class, new SystemFailureSeverityPropertyEditor()
                ))
                .build();
    }

    @Bean
    @StepScope
    public MultiResourceItemReader<SystemFailure> multiSystemFailureItemReader() {
        return new MultiResourceItemReaderBuilder<SystemFailure>()
                .name("systemFailureItemReader")
                .resources(new Resource[] {
                        new FileSystemResource("sample/fixed-length.txt"),
                        new FileSystemResource("sample/fixed-length.2.txt")
                })
                .delegate(systemFailureItemReader())
                .build();
    }

}