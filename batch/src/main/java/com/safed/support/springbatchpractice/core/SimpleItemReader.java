package com.safed.support.springbatchpractice.core;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@StepScope
@Component
public class SimpleItemReader implements ItemReader<Integer> {

    private final List<Integer> LIST;



    public SimpleItemReader(@Value("#{jobParameters['value']}") String value,
                            @Value("#{jobParameters['localDate']}") LocalDate localDate) {

        log.info("parameters: [{}, {}]", value, localDate);

        this.LIST = new ArrayList<>();
        this.LIST.add(0);
        this.LIST.add(1);
        this.LIST.add(2);
        this.LIST.add(3);
        this.LIST.add(4);
        this.LIST.add(5);
        this.LIST.add(6);
        this.LIST.add(7);
        this.LIST.add(8);
        this.LIST.add(9);
        this.LIST.add(10);
    }

    @Override
    public @Nullable Integer read() {
        try {
            return LIST.remove(0);
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }
}
