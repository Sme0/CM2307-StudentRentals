package listings;

/**
 * Enum representing the type of availability for a date range.
 */
public enum AvailabilityType {
    /** Indicates a date range is booked by a renter. */
    BOOKED,
    /** Indicates that the date range has been blocked by the landlord (not available for booking). */
    BLOCKED
}
