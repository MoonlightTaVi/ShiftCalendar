package com.github.tavi.shiftc.util;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class ShiftCalendar {
    
    final long start;
    final int workingDays;
    final int offDays;
    

    public boolean isWorkingDay(final long epochDay) {
        final int diff = getDaysBetween(start, epochDay) % (workingDays + offDays);
        return diff < workingDays;
    }

    public boolean isDayOff(final long epochDay) {
        return !isWorkingDay(epochDay);
    }

    public int getDaysBetween(final long epochDayA, final long epochDayB) {
        return (int) Math.abs(epochDayB - epochDayA);
    }

}
