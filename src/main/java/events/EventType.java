package events;

/**
 * Enum of all supported event types.
 */
public enum EventType {
    /** Event type for user creation. */
    USER_CREATED,
    /** Event type for user deletion. */
    USER_DELETED,
    /** Event type for listing creation. */
    LISTING_CREATED,
    /** Event type for listing deletion. */
    LISTING_DELETED,
    /** Event type for booking creation. */
    BOOKING_CREATED,
    /** Event type for booking deletion. */
    BOOKING_DELETED
}
