package com.example.datetime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 * Утилитный класс для работы с датами и временем.
 */
public final class DateTimeUtils {

    private DateTimeUtils() {
        throw new UnsupportedOperationException("Нельзя создать экземпляр утилитного класса");
    }

    public static String formatDate(LocalDate date, String pattern) {
        validateNotNull(date, "Дата не может быть null");
        DateTimeFormatter formatter = buildFormatter(pattern);
        return date.format(formatter);
    }

    public static String formatDateTime(LocalDateTime dateTime, String pattern) {
        validateNotNull(dateTime, "Дата и время не могут быть null");
        DateTimeFormatter formatter = buildFormatter(pattern);
        return dateTime.format(formatter);
    }

    public static DateDifference calculateDifference(LocalDate startDate, LocalDate endDate) {
        validateNotNull(startDate, "Начальная дата не может быть null");
        validateNotNull(endDate, "Конечная дата не может быть null");

        LocalDate from = startDate;
        LocalDate to = endDate;
        if (startDate.isAfter(endDate)) {
            from = endDate;
            to = startDate;
        }

        Period period = Period.between(from, to);
        long totalDays = ChronoUnit.DAYS.between(from, to);
        return new DateDifference(period.getYears(), period.getMonths(), period.getDays(), totalDays);
    }

    public static boolean isLeapYear(int year) {
        return LocalDate.of(year, 1, 1).isLeapYear();
    }

    public static LocalDate addDays(LocalDate date, long days) {
        validateNotNull(date, "Дата не может быть null");
        return date.plusDays(days);
    }

    public static LocalDate subtractDays(LocalDate date, long days) {
        validateNotNull(date, "Дата не может быть null");
        return date.minusDays(days);
    }

    public static LocalDate addMonths(LocalDate date, long months) {
        validateNotNull(date, "Дата не может быть null");
        return date.plusMonths(months);
    }

    public static LocalDate subtractMonths(LocalDate date, long months) {
        validateNotNull(date, "Дата не может быть null");
        return date.minusMonths(months);
    }

    public static LocalDate addYears(LocalDate date, long years) {
        validateNotNull(date, "Дата не может быть null");
        return date.plusYears(years);
    }

    public static LocalDate subtractYears(LocalDate date, long years) {
        validateNotNull(date, "Дата не может быть null");
        return date.minusYears(years);
    }

    private static DateTimeFormatter buildFormatter(String pattern) {
        validatePattern(pattern);
        try {
            return DateTimeFormatter.ofPattern(pattern);
        } catch (IllegalArgumentException | DateTimeParseException e) {
            throw new IllegalArgumentException("Некорректный шаблон форматирования: " + pattern, e);
        }
    }

    private static void validatePattern(String pattern) {
        validateNotNull(pattern, "Шаблон не может быть null");
        if (pattern.isBlank()) {
            throw new IllegalArgumentException("Шаблон не может быть пустым");
        }
    }

    private static void validateNotNull(Object value, String message) {
        Objects.requireNonNull(value, message);
    }
}
