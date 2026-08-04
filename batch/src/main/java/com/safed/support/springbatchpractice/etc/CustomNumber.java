package com.safed.support.springbatchpractice.etc;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;


@Getter
@RequiredArgsConstructor
public class CustomNumber {

    private final int value;

    @Override
    public String toString() {
        return Integer.valueOf(this.value).toString();
    }

}
