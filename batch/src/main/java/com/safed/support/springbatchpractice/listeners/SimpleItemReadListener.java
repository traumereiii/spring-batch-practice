package com.safed.support.springbatchpractice.listeners;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.listener.ItemReadListener;

@Slf4j
public class SimpleItemReadListener implements ItemReadListener<Integer> {

    @Override
    public void beforeRead() {
        log.info("beforeRead");
    }

    @Override
    public void afterRead(Integer item) {
        log.info("afterRead: {}", item);
    }

    @Override
    public void onReadError(Exception ex) {
        log.info("onReadError");
    }
}
