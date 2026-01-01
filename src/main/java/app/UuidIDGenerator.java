package app;

import java.util.UUID;

class UuidIDGenerator implements IDGenerator{
    @Override
    public String generateUserID() {
        return "U-" + UUID.randomUUID();
    }

    @Override
    public String nextListingID() {
        return "L-" + UUID.randomUUID();
    }

    @Override
    public String nextBookingID() {
        return "B-" + UUID.randomUUID();
    }
}
