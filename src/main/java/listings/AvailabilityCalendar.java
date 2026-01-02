package listings;

import java.time.LocalDate;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;

public class AvailabilityCalendar {

    private final NavigableMap<LocalDate, DateRange> ranges =  new TreeMap<LocalDate, DateRange>();

    public boolean isAvailable(LocalDate start, LocalDate end) {
        validateRange(start, end);

        // Check previous entry
        Map.Entry<LocalDate, DateRange> floorEntry = ranges.floorEntry(start);

        if (floorEntry != null && floorEntry.getValue().overlaps(start, end)) {
            return false;
        }

        // Check next entry
        Map.Entry<LocalDate,  DateRange> ceilingEntry = ranges.ceilingEntry(start);
        return ceilingEntry == null || !ceilingEntry.getValue().overlaps(start, end);
    }

    public void bookDates(LocalDate start, LocalDate end) {
        validateRange(start, end);

        if(!isAvailable(start, end)) {
            throw new IllegalArgumentException("Dates are not available");
        }
        ranges.put(start, new DateRange(start, end, AvailabilityType.BOOKED));
    }

    public void blockDates(LocalDate start, LocalDate end) {
        validateRange(start, end);

        if(!isAvailable(start, end)) {
            throw new IllegalArgumentException("Dates are not available");
        }
        ranges.put(start, new DateRange(start, end, AvailabilityType.BLOCKED));
    }

    public void releaseDatesIfType(LocalDate start, AvailabilityType expectedType) {
        if(start == null) {
            throw new IllegalArgumentException("Start date cannot be null");
        }

        DateRange dateRange = ranges.get(start);

        if(dateRange == null) {
            throw new IllegalArgumentException("No range starting at :" + start);
        }
        if (dateRange.getAvailabilityType() != expectedType) {
            throw new IllegalStateException("AvailabilityType does not match");
        }
        ranges.remove(start);
    }

    public LocalDate getNextAvailableDate(LocalDate after, int requiredDays) {
        Objects.requireNonNull(after);

        if (requiredDays < 1) {
            throw new IllegalArgumentException("RequiredDays must be at least 1");
        }

        LocalDate candidateStart = after;

        for (DateRange range : ranges.tailMap(after, true).values()) {

            LocalDate candidateEnd = candidateStart.plusDays(requiredDays);

            // Checks if there is space before next range
            if (!candidateEnd.isAfter(range.getStart())) {
                return candidateStart;
            }

            // Move candidateStart if range overlaps
            if (!range.getEnd().isBefore(candidateStart)) {
                candidateStart = range.getEnd();
            }
        }
        return candidateStart;
    }


    private void validateRange(LocalDate start, LocalDate end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Dates cannot be null");
        }
        if (!start.isBefore(end)) {
            throw new  IllegalArgumentException("Start date must be before end date");
        }
    }

}
