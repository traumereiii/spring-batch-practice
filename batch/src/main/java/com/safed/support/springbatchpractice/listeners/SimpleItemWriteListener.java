package com.safed.support.springbatchpractice.listeners;

import com.safed.support.springbatchpractice.etc.CustomNumber;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.listener.ItemWriteListener;
import org.springframework.batch.infrastructure.item.Chunk;

@Slf4j
public class SimpleItemWriteListener implements ItemWriteListener<CustomNumber> {

    @Override
    public void beforeWrite(Chunk<? extends CustomNumber> items) {
        log.info("beforeWrite");
    }

    @Override
    public void afterWrite(Chunk<? extends CustomNumber> items) {
        log.info("afterWrite");
    }

    @Override
    public void onWriteError(Exception exception, Chunk<? extends CustomNumber> items) {
        ItemWriteListener.super.onWriteError(exception, items);
    }
}
