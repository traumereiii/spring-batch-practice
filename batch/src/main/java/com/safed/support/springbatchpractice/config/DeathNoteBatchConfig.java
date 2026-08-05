package com.safed.support.springbatchpractice.config;

import com.safed.support.springbatchpractice.dto.DeathNote;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.SystemCommandTasklet;
import org.springframework.batch.infrastructure.item.file.FlatFileItemWriter;
import org.springframework.batch.infrastructure.item.file.MultiResourceItemWriter;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.infrastructure.item.file.builder.MultiResourceItemWriterBuilder;
import org.springframework.batch.infrastructure.item.file.transform.RecordFieldExtractor;
import org.springframework.batch.infrastructure.item.support.ListItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

import java.nio.file.FileSystem;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Configuration
public class DeathNoteBatchConfig {

    private final JobRepository jobRepository;

    @Bean
    public Job deathNoteWriteJob(Step deathNoteWriteStep) {
        return new JobBuilder("deathNoteWriteJob", this.jobRepository)
                .start(deathNoteWriteStep)
                .build();
    }

    @Bean
    public Step deathNoteWriteStep() {
        return new StepBuilder("deathNoteWriteStep", this.jobRepository)
                .<DeathNote, DeathNote>chunk(1)
                .reader(deathNoteListReader())
                .writer(multiResourceItemWriter())
                .build();
    }

//    @Bean
//    @StepScope
//    public ListItemReader<DeathNote> deathNoteListItemReader() {
//        return new ListItemReader<>(List.of(
//                new DeathNote(
//                        "KILL-001",
//                        "김배치",
//                        "2024-01-25",
//                        "CPU 과부하"),
//                new DeathNote(
//                        "KILL-002",
//                        "사불링",
//                        "2024-01-26",
//                        "JVM 스택오버플로우"),
//                new DeathNote(
//                        "KILL-003",
//                        "박탐묘",
//                        "2024-01-27",
//                        "힙 메모리 고갈")
//        ));
//    }

    @Bean
    public ListItemReader<DeathNote> deathNoteListReader() {
        List<DeathNote> deathNotes = new ArrayList<>();
        for (int i = 1; i <= 15; i++) { // 총 15개의 DeathNote 객체 read()
            String id = String.format("KILL-%03d", i);
            LocalDate date = LocalDate.now().plusDays(i);
            deathNotes.add(new DeathNote(
                    id,
                    "피해자" + i,
                    date.format(DateTimeFormatter.ISO_DATE),
                    "처형사유" + i
            ));
        }
        return new ListItemReader<>(deathNotes);
    }

//    @Bean
//    @StepScope
//    public FlatFileItemWriter<DeathNote> deathNoteItemWriter() {
//        return new FlatFileItemWriterBuilder<DeathNote>()
//                .name("deathNoteWriter")
//                .resource(new FileSystemResource("build/death_notes2.csv"))
//                .delimited() // DelimitedLineAggregator 지정
//                .delimiter(",")
////                .sourceType(DeathNote.class)
////                .names("victimId", "victimName", "executionDate", "causeOfDeath")
//                .fieldExtractor(fieldExtractor())
//                .headerCallback(writer -> writer.write("처형ID,피해자명,처형일자,사인"))
//                .build();
//    }

    @Bean
    @StepScope
    public MultiResourceItemWriter<DeathNote> multiResourceItemWriter() {
    return new MultiResourceItemWriterBuilder<DeathNote>()
            .name("multiResourceItemWriter")
            .resource(new FileSystemResource("build/death_note"))
            .itemCountLimitPerResource(5)
            .delegate(deathNoteItemWriter())
            .resourceSuffixCreator(index -> String.format("_%03d.txt", index))
            .build();
    }

    @Bean
    @StepScope
    public FlatFileItemWriter<DeathNote> deathNoteItemWriter() {
        return new FlatFileItemWriterBuilder<DeathNote>()
                .name("deathNoteWriter")
                // .resource(new FileSystemResource("build/death_report.txt"))
                .formatted() // FormatterLineAggregator 지정
                .format("처형 ID: %s | 처형일자: %s | 피해자: %s | 사인: %s")
                .sourceType(DeathNote.class)
                .names("victimId", "executionDate", "victimName", "causeOfDeath")
                .headerCallback(writer -> writer.write("=========처형 기록부========="))
                .footerCallback(writer -> writer.write("=========처형  완료========="))
//                .shouldDeleteIfEmpty(false) // 헤더와 푸터 제외하고 데이터가 쓰여지지 않을 경우 파일 삭제
//                .shouldDeleteIfExists(false) // 파일 존재 시 삭제
//                .append(false) // true 시 shouldDeleteIfExists는 자동으로 false
//                .transactional(true) // default: true, 청크 처리가 정상적으로 완료되어 트랜잭션이 커밋되려고 할 때(beforeCommit() 호출 시) 파일에 씀
//                .forceSync(false) // default: false, true: 디스크 즉시 동기화. 기본으로는 메모리 캐시에 데이터 저장 후 한번에 디스크에 작성.
                .build();
    }


    public RecordFieldExtractor<DeathNote> fieldExtractor() {
        RecordFieldExtractor<DeathNote> fieldExtractor = new RecordFieldExtractor<>(DeathNote.class);
        fieldExtractor.setNames("victimId", "executionDate", "causeOfDeath");
        return fieldExtractor;
    }

}
