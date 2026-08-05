package com.safed.support.springbatchpractice.core;

import com.safed.support.springbatchpractice.dto.SystemFailure;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;

@Slf4j
public class SystemFailureStdoutItemWriter implements ItemWriter<SystemFailure> {

    @Override
    public void write(Chunk<? extends SystemFailure> chunk) throws Exception {
        chunk.getItems().forEach(it -> {
            log.info(it.toString());
        });

    }

}
