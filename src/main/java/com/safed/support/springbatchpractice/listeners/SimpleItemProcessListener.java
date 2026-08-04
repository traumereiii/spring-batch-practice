package com.safed.support.springbatchpractice.listeners;

import com.safed.support.springbatchpractice.etc.CustomNumber;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.core.listener.ItemProcessListener;

@Slf4j
public class SimpleItemProcessListener implements ItemProcessListener<Integer, CustomNumber> {

    @Override
    public void beforeProcess(Integer item) {

    }

    @Override
    public void afterProcess(Integer item, @Nullable CustomNumber result) {

    }

    @Override
    public void onProcessError(Integer item, Exception e) {

    }

}
