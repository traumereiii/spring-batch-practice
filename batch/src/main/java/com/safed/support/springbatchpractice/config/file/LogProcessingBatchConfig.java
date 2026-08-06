package com.safed.support.springbatchpractice.config.file;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Objects;

@RequiredArgsConstructor
//@Configuration
public class LogProcessingBatchConfig {

    private final JobRepository jobRepository;

    @Bean
    public Job logProcessingJob() {
        return new JobBuilder("logProcessingJob", jobRepository)
                .start(createDirectoryStep())
                .next(logCollectionStep())
                //.listener()
                .build();
    }

    /********************************************************************************************/

    @Bean
    public Step createDirectoryStep() {
        return new StepBuilder("createDirectoryStep", jobRepository)
                .tasklet(mkdirTasklet())
                .build();
    }

//    @Bean
//    public Tasklet mkdirTasklet() {
//        SystemCommandTasklet tasklet = new SystemCommandTasklet();
//
//        // tasklet.setWorkingDirectory();
//        tasklet.setCommand(
//                "cmd.exe",
//                "/c",
//                "mkdir collected_logs && dir");
//        tasklet.setTimeout(3000);
//        return tasklet;
//    }

    @Bean
    public Tasklet mkdirTasklet() {
        return (contribution, chunkContext) -> {
            Files.createDirectories(Paths.get("collected_logs"));
            Files.createDirectories(Paths.get("processed_logs"));
            return RepeatStatus.FINISHED;
        };
    }

    /********************************************************************************************/

    @Bean
    public Step logCollectionStep() {
        return new StepBuilder("logCollectionStep", this.jobRepository)
                .tasklet(loggCollectTasklet())
                .build();
    }

//    @Bean
//    @StepScope
//    public Tasklet loggCollectTasklet() {
//        SystemCommandTasklet tasklet = new SystemCommandTasklet();
//        tasklet.setCommand(
//            "cmd.exe",
//            "/c",
//            "copy sample/fixed-length.* collected_logs");
//        tasklet.setTimeout(3000);
//        return tasklet;
//    }

    @Bean
    @StepScope
    public Tasklet loggCollectTasklet() {
        return ((contribution, chunkContext) -> {
            Arrays.stream(Objects.requireNonNull(Paths.get("sample").toFile().listFiles()))
                            .filter(it -> it.getName().startsWith("fixed-length"))
                            .forEach(it -> {
                                Paths.get("collected_logs", it.getName());
                                try {
                                    Files.copy(
                                            it.toPath(),
                                            Paths.get("collected_logs", it.getName()),
                                            StandardCopyOption.REPLACE_EXISTING
                                    );
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            });
            return RepeatStatus.FINISHED;
        });
    }

    /********************************************************************************************/


    /********************************************************************************************/
}
