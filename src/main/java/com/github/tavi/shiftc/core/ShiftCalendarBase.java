package com.github.tavi.shiftc.core;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


/**
 * The base utility class for shift calculator.
 */
@AllArgsConstructor
@NoArgsConstructor
public class ShiftCalendarBase {
    
    /** 
     * This epoch day corresponds to the first working day.
     * For example, for a usual 5/2 week it can be any Monday.
     */
    @Setter @Getter
    long startEpochDay = LocalDate.now().toEpochDay();

    /** The number of consequtive working days. */
    @Setter @Getter
    int workingDays = 2;
    /** The number of consequtive off-work days. */
    @Setter @Getter
    int offDays = 2;

    /**
     * Accepts the start date as a string of the default date format
     * (yyyy-MM-dd), for example: 2011-12-31.
     * 
     * @param startDate      Any date that represents the first working day.
     */
    public void setStartDate(final String startDate) {
        startEpochDay = LocalDate.parse(startDate).toEpochDay();
    }

    /**
     * Checks if the epoch day is a working day.
     * 
     * @param epochDay      An epoch day count starts at 1970-01-01 
     *                      and is incremented with each day after this date.
     * @return              {@code true} if you will work / worked on this day;
     *                      {@code false} if it is a day-off.
     */
    public boolean test(final long epochDay) {
        // Difference between days
        final int diff = (int) (epochDay - startEpochDay);
        if (diff == 0)
            return true;
        // Full working "week"
        final int mod = workingDays + offDays;
        if (mod == 0)
            return false;
        // Normalization helps if epochDay is before the start date
        return ((diff % mod) + mod) % mod < workingDays;
    }

    /**
     * Checks if the date is a working day.
     * 
     * @param date          This string should follow the default pattern:
     *                      "yyyy-MM-dd".
     * @return              {@code true} if you will work / worked on this day;
     *                      {@code false} if it is a day-off.
     */
    public boolean test(final String date) {
        return test(LocalDate.parse(date).toEpochDay());
    }


    @Override
    public boolean equals(final Object obj) {
        if (obj == null)
            return false;
        if (obj instanceof final ShiftCalendarBase o) {
            return 
                startEpochDay == o.startEpochDay && 
                workingDays == o.workingDays && 
                offDays == o.offDays;
        }
        return false;
    }
}
