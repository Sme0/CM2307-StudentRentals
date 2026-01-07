package app;

import java.util.UUID;

/**
 * Implementation of {@link IDGenerator} that generates unique IDs using UUIDs.
 */
class UuidIDGenerator implements IDGenerator {
    @Override
    public String generateUserID() {
        return "U-" + UUID.randomUUID();
    }

    @Override
    public String generateListingID() {
        return "L-" + UUID.randomUUID();
    }

    @Override
    public String generateBookingID() {
        return "B-" + UUID.randomUUID();
    }
}
