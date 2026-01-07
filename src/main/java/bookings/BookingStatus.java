package bookings;

/**
 * Enum representing the possible statuses of a booking
 */
public enum BookingStatus {
    /** Booking is pending and awaiting approval from the landlord */
    PENDING,
    /** Booking is awaiting payment from the renter */
    AWAITING_PAYMENT,
    /** Booking has been confirmed */
    CONFIRMED,
    /** Booking has been declined */
    DECLINED,
    /** Booking has been cancelled */
    CANCELLED
}
