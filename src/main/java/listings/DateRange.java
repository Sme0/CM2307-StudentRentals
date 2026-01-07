package listings;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a range of dates with an associated {@link AvailabilityType}.
 */
public class DateRange {

    private final LocalDate start;
    private final LocalDate end;
    private final AvailabilityType availabilityType;

    /**
     * Constructs a Date range instance.
     *
     * @param start start date (inclusive)
     * @param end end date (inclusive)
     * @param availabilityType type of availability
     * @throws IllegalArgumentException if start is not before end
     * @throws NullPointerException if any argument is null
     */
    public DateRange(LocalDate start, LocalDate end, AvailabilityType availabilityType) {

        this.start = Objects.requireNonNull(start);
        this.end = Objects.requireNonNull(end);
        this.availabilityType = Objects.requireNonNull(availabilityType);

        if (!start.isBefore(end)) {
            throw new IllegalArgumentException("Start date must be before end date");
        }
    }

    /**
     * Gets the start date of the range (inclusive).
     *
     * @return the start date
     */
    public LocalDate getStart() {
        return start;
    }

    /**
     * Gets the end date of the range (inclusive).
     *
     * @return the end date
     */    public LocalDate getEnd() {
        return end;
    }

    /**
     * Gets the availability type of the date range.
     *
     * @return the availability type
     */
    public AvailabilityType getAvailabilityType() {
        return availabilityType;
    }

    /**
     * Checks if a date range overlaps with another date range.
     *
     * @param otherStart start date of the other date range (inclusive)
     * @param otherEnd end date of the other date range (inclusive)
     * @return true if the ranges overlap, false otherwise
     * @throws IllegalArgumentException if otherStart is not before otherEnd
     * @throws NullPointerException if any argument is null
     */
    public boolean overlaps(LocalDate otherStart,  LocalDate otherEnd) {

        Objects.requireNonNull(otherStart);
        Objects.requireNonNull(otherEnd);
        if (!otherStart.isBefore(otherEnd)) {
            throw new  IllegalArgumentException("Start date must be before end date");
        }

        // Returns true if overlapping
        return start.isBefore(otherEnd) && otherStart.isBefore(end);
    }
}