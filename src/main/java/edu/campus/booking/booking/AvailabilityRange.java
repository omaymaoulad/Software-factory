package edu.campus.booking.booking;

import java.time.LocalTime;

public class AvailabilityRange {

    private final LocalTime startTime;
    private final LocalTime endTime;

    public AvailabilityRange(LocalTime startTime, LocalTime endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public String getLabel() {
        return startTime + "-" + endTime;
    }
}
