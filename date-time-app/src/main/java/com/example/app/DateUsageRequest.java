package com.example.app;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@Builder
@ToString
public class DateUsageRequest {
    private final LocalDate firstDate;
    private final LocalDate secondDate;
    private final String pattern;
    private final int daysToAdd;
    private final int monthsToSubtract;
    private final int yearsToAdd;
}
