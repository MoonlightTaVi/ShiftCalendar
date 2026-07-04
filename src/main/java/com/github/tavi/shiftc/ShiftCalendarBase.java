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
        final int diff = (int) Math.abs(epochDay - start);
        return diff  % (workingDays + offDays) < workingDays;
    }

    public boolean test(final String date) {
        return test(LocalDate.parse(date).toEpochDay());
    }

}
