package com.safed.support.springbatchpractice.listeners;

import com.safed.support.springbatchpractice.etc.CustomNumber;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.listener.ChunkListener;
import org.springframework.batch.infrastructure.item.Chunk;

@Slf4j
public class SimpleChunkListener implements ChunkListener<Integer, CustomNumber> {

    @Override
    public void beforeChunk(Chunk chunk) {
        log.info("beforeChunk");
    }

    @Override
    public void afterChunk(Chunk chunk) {
        log.info("afterChunk");
    }

    @Override
    public void onChunkError(Exception exception, Chunk chunk) {
        log.info("onChunkError: [{}] [{}] ", exception, chunk);
    }

}
