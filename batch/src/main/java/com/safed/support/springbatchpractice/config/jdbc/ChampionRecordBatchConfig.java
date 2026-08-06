package com.safed.support.springbatchpractice.config.jdbc;


import com.safed.support.springbatchpractice.config.JobBuilderFactory;
import com.safed.support.springbatchpractice.config.StepBuilderFactory;
import com.safed.support.springbatchpractice.dto.Champion;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.RunIdIncrementer;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.infrastructure.item.database.JdbcPagingItemReader;
import org.springframework.batch.infrastructure.item.database.Order;
import org.springframework.batch.infrastructure.item.database.builder.JdbcPagingItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.FlatFileItemWriter;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.infrastructure.item.json.JacksonJsonObjectMarshaller;
import org.springframework.batch.infrastructure.item.json.JsonFileItemWriter;
import org.springframework.batch.infrastructure.item.json.builder.JsonFileItemWriterBuilder;
import org.springframework.batch.infrastructure.item.support.CompositeItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

import javax.sql.DataSource;
import java.util.List;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@Configuration
public class ChampionRecordBatchConfig {

    private final DataSource dataSource;
    private final JobBuilderFactory jobBuilderFactory;
    private final StepBuilderFactory stepBuilderFactory;

    @Bean
    public Job championRecordJob() throws Exception {
        return jobBuilderFactory.get("championRecordJob")
                .start(championRecordStep())
                .incrementer(new RunIdIncrementer())
                .build();
    }

    @Bean
    public Step championRecordStep() throws Exception {
        return stepBuilderFactory.get("championRecordStep")
                .<Champion, Champion>chunk(1)
                .reader(championItemReader())
                .writer(compositeItemWriter())
                .build();
    }

    // 커서
//    @Bean
//    @StepScope
//    public JdbcCursorItemReader<Champion> championItemReader() {
//        return new JdbcCursorItemReaderBuilder<Champion>()
//                .name("championItemReader")
//                .dataSource(dataSource)
//                .sql("select * from champions where region = ?")
//                .queryArguments("IONIA")
//                .beanRowMapper(Champion.class)
//                .fetchSize(10)
//                .build();
//    }

    // 페이징
    @Bean
    @StepScope
    public JdbcPagingItemReader<Champion> championItemReader() throws Exception {
        return new JdbcPagingItemReaderBuilder<Champion>()
                .name("championItemReader")
                .dataSource(dataSource)
                .selectClause("select *")
                .fromClause("from champions")
                .whereClause("where region = :region")
                .sortKeys(Map.of("name_ko", Order.ASCENDING))
                .parameterValues(Map.of(
                        "region", "NOXUS"
                ))
                .beanRowMapper(Champion.class)
                .build();
    }

    @Bean
    @StepScope
    public CompositeItemWriter<Champion> compositeItemWriter() {
        CompositeItemWriter<Champion> itemWriter = new CompositeItemWriter<>();
        itemWriter.setDelegates(
                List.of(
                        championJsonFileItemWriter(),
                        championFlatFileItemWriter()
                )
        );
        return itemWriter;
    }

    @Bean
    @StepScope
    public JsonFileItemWriter<Champion> championJsonFileItemWriter() {
        return new JsonFileItemWriterBuilder<Champion>()
                .name("championFlatFileItemWriter")
                .resource(new FileSystemResource("build/noxus.json"))
                .jsonObjectMarshaller(new JacksonJsonObjectMarshaller<>())
                .build();
    }

    @Bean
    @StepScope
    public FlatFileItemWriter<Champion> championFlatFileItemWriter() {
        return new FlatFileItemWriterBuilder<Champion>()
                .name("championFlatFileItemWriter")
                .resource(new FileSystemResource("build/noxus.csv"))
                .delimited()
                .delimiter(",")
                .sourceType(Champion.class)
                .names(
                          "id"
                        , "championKey"
                        , "nameKo"
                        , "nameEn"
                        , "title"
                        , "region"
                        , "role"
                        , "resourceType"
                        , "releaseDate"
                )
                .build();
    }

}
