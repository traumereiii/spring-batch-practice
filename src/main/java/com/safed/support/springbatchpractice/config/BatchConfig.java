package com.safed.support.springbatchpractice.config;

import com.safed.support.springbatchpractice.core.SimpleItemProcessor;
import com.safed.support.springbatchpractice.core.SimpleItemReader;
import com.safed.support.springbatchpractice.core.SimpleItemWriter;
import com.safed.support.springbatchpractice.etc.CustomNumber;
import com.safed.support.springbatchpractice.listeners.SimpleChunkListener;
import com.safed.support.springbatchpractice.listeners.SimpleItemReadListener;
import com.safed.support.springbatchpractice.listeners.SimpleJobListener;
import com.safed.support.springbatchpractice.listeners.SimpleStepListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.support.DefaultBatchConfiguration;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Slf4j
@EnableBatchProcessing
@RequiredArgsConstructor
@Configuration
public class BatchConfig extends DefaultBatchConfiguration {


    private Integer count = 0;

    @Bean
    public Job simpleJob(JobRepository jobRepository) {
        return new JobBuilder("simpleJob", jobRepository)
                .listener(new SimpleJobListener())

                .start(simpleStep(null))
                .build();
    }

//    @Bean
//    public Step simpleStep(JobRepository jobRepository) {
//        return new StepBuilder("simpleStep", jobRepository)
//                .listener(new SimpleStepListener())
//                .tasklet((tasklet, transactionManager) -> {
//
//                    if (count < 10) {
//                        log.info("count: {}", count);
//                        count++;
//                        return RepeatStatus.CONTINUABLE;
//                    } else {
//                        log.info("finish");
//                        return RepeatStatus.FINISHED;
//                    }
//                })
//                .build();
//    }

    @Bean
    public Step simpleStep(JobRepository jobRepository) {
        return new StepBuilder("simpleStep", jobRepository)

                .listener(new SimpleStepListener())
                .listener(new SimpleChunkListener())
                .<Integer, CustomNumber>chunk(3)
                .reader(new SimpleItemReader())
                .listener(new SimpleItemReadListener())
                .processor(new SimpleItemProcessor())
                .writer(new SimpleItemWriter())
                .build();
    }

}

