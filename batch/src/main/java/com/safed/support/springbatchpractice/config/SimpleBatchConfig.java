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
import org.springframework.batch.core.configuration.support.DefaultBatchConfiguration;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.AbstractPlatformTransactionManager;


@Slf4j
@RequiredArgsConstructor
// @Configuration
public class SimpleBatchConfig {

    private Integer count = 0;

    private final JobRepository jobRepository;
    private final SimpleItemReader simpleItemReader;

    @Bean
    public Job simpleJob() {
        return new JobBuilder("simpleJob", this.jobRepository)
                .listener(new SimpleJobListener())
                .start(simpleStep())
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
    public Step simpleStep() {
        return new StepBuilder("simpleStep", this.jobRepository)

                .listener(new SimpleStepListener())
                .listener(new SimpleChunkListener())
                .<Integer, CustomNumber>chunk(3)
                .reader(simpleItemReader)
                .listener(new SimpleItemReadListener())
                .processor(new SimpleItemProcessor())
                .writer(new SimpleItemWriter())
                .build();
    }

}

