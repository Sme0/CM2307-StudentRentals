package listings;

import java.time.LocalDate;
import java.util.Objects;

public class DateRange {

    private final LocalDate start;
    private final LocalDate end;
    private final AvailabilityType availabilityType;

    public DateRange(LocalDate start, LocalDate end, AvailabilityType availabilityType) {

        this.start = Objects.requireNonNull(start);
        this.end = Objects.requireNonNull(end);
        this.availabilityType = Objects.requireNonNull(availabilityType);

        if (!start.isBefore(end)) {
            throw new IllegalArgumentException("Start date must be before end date");
        }
    }

    public LocalDate getStart() {
        return start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public AvailabilityType getAvailabilityType() {
        return availabilityType;
    }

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