package com.example.datetime;

import java.util.Objects;

/**
 * Результат вычисления разницы между двумя датами.
 * Хранит разницу в годах, месяцах, днях и общее количество дней.
 */
public final class DateDifference {
    private final int years;
    private final int months;
    private final int days;
    private final long totalDays;

    public DateDifference(int years, int months, int days, long totalDays) {
        this.years = years;
        this.months = months;
        this.days = days;
        this.totalDays = totalDays;
    }

    public int getYears() {
        return years;
    }

    public int getMonths() {
        return months;
    }

    public int getDays() {
        return days;
    }

    public long getTotalDays() {
        return totalDays;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DateDifference that)) {
            return false;
        }
        return years == that.years
                && months == that.months
                && days == that.days
                && totalDays == that.totalDays;
    }

    @Override
    public int hashCode() {
        return Objects.hash(years, months, days, totalDays);
    }

    @Override
    public String toString() {
        return "DateDifference{" +
                "years=" + years +
                ", months=" + months +
                ", days=" + days +
                ", totalDays=" + totalDays +
                '}';
    }
}
