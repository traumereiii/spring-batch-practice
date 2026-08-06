package com.safed.support.springbatchpractice.config.file;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.json.JacksonJsonObjectMarshaller;
import org.springframework.batch.infrastructure.item.json.JacksonJsonObjectReader;
import org.springframework.batch.infrastructure.item.json.JsonFileItemWriter;
import org.springframework.batch.infrastructure.item.json.JsonItemReader;
import org.springframework.batch.infrastructure.item.json.builder.JsonFileItemWriterBuilder;
import org.springframework.batch.infrastructure.item.json.builder.JsonItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@RequiredArgsConstructor
//@Configuration
public class SystemDeathBatchConfig {

    private final JobRepository jobRepository;
    private final ObjectMapper objectMapper;

    @Bean
    public Job systemDeathJob() {
        return new JobBuilder("systemDeathJob", this.jobRepository)
                .start(systemDeathStep())
                .build();
    }

    @Bean
    public Step systemDeathStep() {
        return new StepBuilder("systemDeathStep", this.jobRepository)
                .<SystemDeath, SystemDeath>chunk(1)
                .reader(systemDeathItemReader())
                .writer(systemDeathItemWriter())
                .build();
    }

//    @Bean
//    @StepScope
//    public FlatFileItemReader<SystemDeath> systemDeathItemReader() {
//        return new FlatFileItemReaderBuilder<SystemDeath>()
//                .name("systemDeathItemReader")
//                .resource(new FileSystemResource("sample/system_death.jsonl"))
//                .lineMapper((line, lineNumber) -> objectMapper.readValue(line, SystemDeath.class))
//                .build();
//    }

//    @Bean
//    @StepScope
//    public FlatFileItemReader<SystemDeath> systemDeathItemReader() {
//        return new FlatFileItemReaderBuilder<SystemDeath>()
//                .name("systemDeathItemReader")
//                .resource(new FileSystemResource("sample/system_death_2.jsonl"))
//                .lineMapper((line, lineNumber) -> objectMapper.readValue(line, SystemDeath.class))
//                .linesToSkip(1)
//                .recordSeparatorPolicy(new JsonRecordSeparatorPolicy())  // JSON 경계 감지기 장착
//                .build();
//    }

    @Bean
    @StepScope
    public JsonItemReader<SystemDeath> systemDeathItemReader() {
        return new JsonItemReaderBuilder<SystemDeath>()
                .name("systemDeathItemReader")
                .jsonObjectReader(new JacksonJsonObjectReader<>(SystemDeath.class))
                .resource(new FileSystemResource("sample/system_death_one.json"))
                .build();
    }

//    @Bean
//    @StepScope
//    public FlatFileItemWriter<SystemDeath> systemDeathItemWriter() {
//        return new FlatFileItemWriterBuilder<SystemDeath>()
//                .name("systemDeathItemWriter")
//                .resource(new FileSystemResource("build/system_death2.csv"))
//                .delimited()
//                .delimiter(",")
//                .names("command", "cpu", "status")
//                .build();
//    }

    @Bean
    @StepScope
    public JsonFileItemWriter<SystemDeath> systemDeathItemWriter() {
        return new JsonFileItemWriterBuilder<SystemDeath>()
                .name("systemDeathItemWriter")
                .resource(new FileSystemResource("build/system_death_out.json"))
                .jsonObjectMarshaller(new JacksonJsonObjectMarshaller<>())
                .build();
    }


    public record SystemDeath(String command, Integer cpu, String status){}

}
