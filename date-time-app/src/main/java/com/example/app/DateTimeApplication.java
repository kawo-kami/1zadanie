package com.example.app;

import com.example.datetime.DateDifference;
import com.example.datetime.DateTimeUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DateTimeApplication {

    public static void main(String[] args) {
        DateUsageRequest request = DateUsageRequest.builder()
                .firstDate(LocalDate.of(2024, 2, 29))
                .secondDate(LocalDate.of(2026, 4, 8))
                .pattern("dd.MM.yyyy")
                .daysToAdd(10)
                .monthsToSubtract(2)
                .yearsToAdd(1)
                .build();

        System.out.println("Пример объекта, созданного через Lombok Builder:");
        System.out.println(request);
        System.out.println();

        String formattedDate = DateTimeUtils.formatDate(request.getFirstDate(), request.getPattern());
        String formattedDateTime = DateTimeUtils.formatDateTime(LocalDateTime.of(2026, 4, 8, 12, 45), "dd.MM.yyyy HH:mm");
        DateDifference difference = DateTimeUtils.calculateDifference(request.getFirstDate(), request.getSecondDate());

        System.out.println("Форматирование даты: " + formattedDate);
        System.out.println("Форматирование даты и времени: " + formattedDateTime);
        System.out.println("Разница между датами: " + difference);
        System.out.println("2024 год високосный? " + DateTimeUtils.isLeapYear(2024));
        System.out.println("Добавить дни: " + DateTimeUtils.addDays(request.getFirstDate(), request.getDaysToAdd()));
        System.out.println("Вычесть месяцы: " + DateTimeUtils.subtractMonths(request.getSecondDate(), request.getMonthsToSubtract()));
        System.out.println("Добавить годы: " + DateTimeUtils.addYears(request.getFirstDate(), request.getYearsToAdd()));
    }
}
