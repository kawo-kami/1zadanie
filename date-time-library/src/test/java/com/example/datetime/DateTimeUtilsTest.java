package com.example.datetime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class DateTimeUtilsTest {

    @Test
    @DisplayName("formatDate должен форматировать дату по шаблону")
    void shouldFormatDate() {
        LocalDate date = LocalDate.of(2024, 2, 29);

        String result = DateTimeUtils.formatDate(date, "dd.MM.yyyy");

        assertEquals("29.02.2024", result);
    }

    @Test
    @DisplayName("formatDateTime должен форматировать дату и время по шаблону")
    void shouldFormatDateTime() {
        LocalDateTime dateTime = LocalDateTime.of(2024, 10, 5, 14, 30, 45);

        String result = DateTimeUtils.formatDateTime(dateTime, "dd.MM.yyyy HH:mm:ss");

        assertEquals("05.10.2024 14:30:45", result);
    }

    @Test
    @DisplayName("formatDate должен выбрасывать исключение при null дате")
    void shouldThrowWhenFormatDateWithNullDate() {
        NullPointerException exception = assertThrows(NullPointerException.class,
                () -> DateTimeUtils.formatDate(null, "dd.MM.yyyy"));

        assertEquals("Дата не может быть null", exception.getMessage());
    }

    @Test
    @DisplayName("formatDateTime должен выбрасывать исключение при null значении")
    void shouldThrowWhenFormatDateTimeWithNullDateTime() {
        NullPointerException exception = assertThrows(NullPointerException.class,
                () -> DateTimeUtils.formatDateTime(null, "dd.MM.yyyy HH:mm"));

        assertEquals("Дата и время не могут быть null", exception.getMessage());
    }

    @Test
    @DisplayName("formatDate должен выбрасывать исключение при null шаблоне")
    void shouldThrowWhenPatternIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class,
                () -> DateTimeUtils.formatDate(LocalDate.now(), null));

        assertEquals("Шаблон не может быть null", exception.getMessage());
    }

    @Test
    @DisplayName("formatDate должен выбрасывать исключение при пустом шаблоне")
    void shouldThrowWhenPatternIsBlank() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> DateTimeUtils.formatDate(LocalDate.now(), "   "));

        assertEquals("Шаблон не может быть пустым", exception.getMessage());
    }

    @Test
    @DisplayName("formatDate должен выбрасывать исключение при некорректном шаблоне")
    void shouldThrowWhenPatternIsInvalid() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> DateTimeUtils.formatDate(LocalDate.now(), "invalid-pattern-%"));

        assertTrue(exception.getMessage().contains("Некорректный шаблон форматирования"));
    }

    @Test
    @DisplayName("calculateDifference должен считать разницу между датами")
    void shouldCalculateDifference() {
        LocalDate start = LocalDate.of(2020, 1, 15);
        LocalDate end = LocalDate.of(2023, 3, 20);

        DateDifference result = DateTimeUtils.calculateDifference(start, end);

        assertAll(
                () -> assertEquals(3, result.getYears()),
                () -> assertEquals(2, result.getMonths()),
                () -> assertEquals(5, result.getDays()),
                () -> assertEquals(1160, result.getTotalDays())
        );
    }

    @Test
    @DisplayName("calculateDifference должен корректно работать при одинаковых датах")
    void shouldCalculateZeroDifferenceForSameDates() {
        LocalDate date = LocalDate.of(2024, 1, 1);

        DateDifference result = DateTimeUtils.calculateDifference(date, date);

        assertAll(
                () -> assertEquals(0, result.getYears()),
                () -> assertEquals(0, result.getMonths()),
                () -> assertEquals(0, result.getDays()),
                () -> assertEquals(0, result.getTotalDays())
        );
    }

    @Test
    @DisplayName("calculateDifference должен возвращать положительную разницу независимо от порядка дат")
    void shouldCalculateAbsoluteDifferenceRegardlessOfOrder() {
        LocalDate later = LocalDate.of(2025, 7, 10);
        LocalDate earlier = LocalDate.of(2024, 6, 1);

        DateDifference result = DateTimeUtils.calculateDifference(later, earlier);

        assertAll(
                () -> assertEquals(1, result.getYears()),
                () -> assertEquals(1, result.getMonths()),
                () -> assertEquals(9, result.getDays()),
                () -> assertEquals(404, result.getTotalDays())
        );
    }

    @Test
    @DisplayName("calculateDifference должен выбрасывать исключение при null начальной дате")
    void shouldThrowWhenStartDateIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class,
                () -> DateTimeUtils.calculateDifference(null, LocalDate.now()));

        assertEquals("Начальная дата не может быть null", exception.getMessage());
    }

    @Test
    @DisplayName("calculateDifference должен выбрасывать исключение при null конечной дате")
    void shouldThrowWhenEndDateIsNull() {
        NullPointerException exception = assertThrows(NullPointerException.class,
                () -> DateTimeUtils.calculateDifference(LocalDate.now(), null));

        assertEquals("Конечная дата не может быть null", exception.getMessage());
    }

    @Test
    @DisplayName("isLeapYear должен возвращать true для високосного года")
    void shouldReturnTrueForLeapYear() {
        assertTrue(DateTimeUtils.isLeapYear(2024));
    }

    @Test
    @DisplayName("isLeapYear должен возвращать false для невисокосного года")
    void shouldReturnFalseForNonLeapYear() {
        assertFalse(DateTimeUtils.isLeapYear(2023));
    }

    @Test
    @DisplayName("addDays должен добавлять дни к дате")
    void shouldAddDays() {
        LocalDate result = DateTimeUtils.addDays(LocalDate.of(2024, 1, 31), 10);
        assertEquals(LocalDate.of(2024, 2, 10), result);
    }

    @Test
    @DisplayName("subtractDays должен вычитать дни из даты")
    void shouldSubtractDays() {
        LocalDate result = DateTimeUtils.subtractDays(LocalDate.of(2024, 3, 1), 1);
        assertEquals(LocalDate.of(2024, 2, 29), result);
    }

    @Test
    @DisplayName("addMonths должен добавлять месяцы с корректировкой даты")
    void shouldAddMonths() {
        LocalDate result = DateTimeUtils.addMonths(LocalDate.of(2024, 1, 31), 1);
        assertEquals(LocalDate.of(2024, 2, 29), result);
    }

    @Test
    @DisplayName("subtractMonths должен вычитать месяцы с корректировкой даты")
    void shouldSubtractMonths() {
        LocalDate result = DateTimeUtils.subtractMonths(LocalDate.of(2024, 3, 31), 1);
        assertEquals(LocalDate.of(2024, 2, 29), result);
    }

    @Test
    @DisplayName("addYears должен добавлять годы с корректировкой високосной даты")
    void shouldAddYears() {
        LocalDate result = DateTimeUtils.addYears(LocalDate.of(2024, 2, 29), 1);
        assertEquals(LocalDate.of(2025, 2, 28), result);
    }

    @Test
    @DisplayName("subtractYears должен вычитать годы с корректировкой високосной даты")
    void shouldSubtractYears() {
        LocalDate result = DateTimeUtils.subtractYears(LocalDate.of(2024, 2, 29), 1);
        assertEquals(LocalDate.of(2023, 2, 28), result);
    }

    @Test
    @DisplayName("методы изменения даты должны выбрасывать исключение при null дате")
    void shouldThrowWhenDateIsNullInMutationMethods() {
        assertAll(
                () -> assertEquals("Дата не может быть null",
                        assertThrows(NullPointerException.class,
                                () -> DateTimeUtils.addDays(null, 1)).getMessage()),
                () -> assertEquals("Дата не может быть null",
                        assertThrows(NullPointerException.class,
                                () -> DateTimeUtils.subtractDays(null, 1)).getMessage()),
                () -> assertEquals("Дата не может быть null",
                        assertThrows(NullPointerException.class,
                                () -> DateTimeUtils.addMonths(null, 1)).getMessage()),
                () -> assertEquals("Дата не может быть null",
                        assertThrows(NullPointerException.class,
                                () -> DateTimeUtils.subtractMonths(null, 1)).getMessage()),
                () -> assertEquals("Дата не может быть null",
                        assertThrows(NullPointerException.class,
                                () -> DateTimeUtils.addYears(null, 1)).getMessage()),
                () -> assertEquals("Дата не может быть null",
                        assertThrows(NullPointerException.class,
                                () -> DateTimeUtils.subtractYears(null, 1)).getMessage())
        );
    }

    @Test
    @DisplayName("DateDifference должен корректно реализовывать equals, hashCode и toString")
    void shouldSupportValueSemanticsForDateDifference() {
        DateDifference first = new DateDifference(1, 2, 3, 400);
        DateDifference second = new DateDifference(1, 2, 3, 400);

        assertAll(
                () -> assertEquals(first, second),
                () -> assertEquals(first.hashCode(), second.hashCode()),
                () -> assertTrue(first.toString().contains("years=1")),
                () -> assertTrue(first.toString().contains("months=2")),
                () -> assertTrue(first.toString().contains("days=3")),
                () -> assertTrue(first.toString().contains("totalDays=400"))
        );
    }

    @Test
    @DisplayName("конструктор утилитного класса должен быть недоступен для использования")
    void shouldPreventInstantiationOfUtilityClass() throws Exception {
        Constructor<DateTimeUtils> constructor = DateTimeUtils.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        InvocationTargetException exception = assertThrows(InvocationTargetException.class, constructor::newInstance);

        assertInstanceOf(UnsupportedOperationException.class, exception.getCause());
        assertEquals("Нельзя создать экземпляр утилитного класса", exception.getCause().getMessage());
    }
}
