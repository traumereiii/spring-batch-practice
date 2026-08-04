package com.safed.support.springbatchpractice.core;

import com.safed.support.springbatchpractice.etc.CustomNumber;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

public class SimpleItemProcessor implements ItemProcessor<Integer, CustomNumber> {

    @Override
    public @Nullable CustomNumber process(Integer item) {

        if (item % 2 == 0) {
            return new CustomNumber(item);
        }

        return null;
    }

}
