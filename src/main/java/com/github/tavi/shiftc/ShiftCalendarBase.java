package com.github.tavi.shiftc;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@AllArgsConstructor
@NoArgsConstructor
public class ShiftCalendarBase {
    
    @Setter @Getter
    long start;
    @Setter @Getter
    int workingDays;
    @Setter @Getter
    int offDays;

    public void setStartDate(final String date) {
        start = LocalDate.parse(date).toEpochDay();
    }

    public boolean test(final long epochDay) {
        // Difference between days
        final int diff = (int) (epochDay - start);
        // Full working "week"
        final int mod = workingDays + offDays;
        // Normalization helps if epochDay is before the start date
        return ((diff % mod) + mod) % mod < workingDays;
    }

    public boolean test(final String date) {
        return test(LocalDate.parse(date).toEpochDay());
    }

}
