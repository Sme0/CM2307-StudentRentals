package listings;

import java.time.LocalDate;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;

/**
 * Manages availability for a {@link Listing} using date ranges.
 */
public class AvailabilityCalendar {

    /** Stores date ranges by their start date. */
    private final NavigableMap<LocalDate, DateRange> ranges = new TreeMap<>();

    /**
     * Checks if a given date range is available (not booked or blocked).
     *
     * @param start the start date (inclusive)
     * @param end the end date (inclusive)
     * @return true if available, false otherwise
     */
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

    /**
     * Books the given date range if available.
     *
     * @param start start date (inclusive)
     * @param end end date (inclusive)
     * @throws IllegalArgumentException if date range is not available
     */
    public void bookDates(LocalDate start, LocalDate end) {
        validateRange(start, end);

        if(!isAvailable(start, end)) {
            throw new IllegalArgumentException("Dates are not available");
        }
        ranges.put(start, new DateRange(start, end, AvailabilityType.BOOKED));
    }

    /**
     * Blocks the given date range if available.
     *
     * @param start start date (inclusive)
     * @param end end date (inclusive)
     * @throws IllegalArgumentException if date range is not available
     */
    public void blockDates(LocalDate start, LocalDate end) {
        validateRange(start, end);

        if(!isAvailable(start, end)) {
            throw new IllegalArgumentException("Dates are not available");
        }
        ranges.put(start, new DateRange(start, end, AvailabilityType.BLOCKED));
    }

    /**
     * Releases a date range if its type matches the expected type.
     *
     * @param start start date of the range
     * @param expectedType expected availability type
     * @throws IllegalArgumentException if there is no range
     * @throws IllegalStateException if the availability type does not match
     */
    public void releaseDatesIfType(LocalDate start, AvailabilityType expectedType) {
        if(start == null) {
            throw new IllegalArgumentException("Start date cannot be null");
        }

        DateRange dateRange = ranges.get(start);

        if(dateRange == null) {
            throw new IllegalArgumentException("No range starting from " + start);
        }
        if (dateRange.getAvailabilityType() != expectedType) {
            throw new IllegalStateException("AvailabilityType does not match");
        }
        ranges.remove(start);
    }

    /**
     * Finds the next available start date after a given date for a required number of days.
     *
     * @param after date after which to search
     * @param requiredDays number of consecutive days required
     * @return next available start date
     * @throws IllegalArgumentException if requiredDays < 1
     */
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

    /**
     * Validates that the date range is not null and start is before end.
     *
     * @param start start date
     * @param end end date
     * @throws IllegalArgumentException if invalid
     */
    private void validateRange(LocalDate start, LocalDate end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Dates cannot be null");
        }
        if (!start.isBefore(end)) {
            throw new  IllegalArgumentException("Start date must be before end date");
        }
    }

}
