package com.safed.support.springbatchpractice.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class SystemFailure {
    private String errorId;
    private LocalDateTime errorDateTime;
    // private String errorDateTime;
    private SystemFailureSeverity severity;
    private Integer processId;
    private String errorMessage;
}
