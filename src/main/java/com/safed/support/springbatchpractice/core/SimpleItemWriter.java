package com.safed.support.springbatchpractice.core;

import com.safed.support.springbatchpractice.etc.CustomNumber;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
public class SimpleItemWriter implements ItemWriter<CustomNumber> {

    @Override
    public void write(Chunk<? extends CustomNumber> chunk) throws Exception {
        String values = chunk.getItems().stream()
                .map(CustomNumber::toString)
                .collect(Collectors.joining(","));

        log.info("itemWriter: {}", values);
    }

}
