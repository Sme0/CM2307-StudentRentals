package users;

/**
 * Represents a renter user in the system
 * Renters can book listings but cannot publish listings or manage users
 */
public class Renter extends User {

    protected Renter(Builder builder) {
        super(builder);
    }

    @Override
    public UserRole getRole() {
        return UserRole.RENTER;
    }

    @Override
    public boolean canPublishListing() {
        return false;
    }

    @Override
    public boolean canBookListing() {
        return true;
    }

    @Override
    public boolean canManageUsers() {
        return false;
    }

    /**
     * Builder class for constructing {@link Renter} instances.
     */
    public static class Builder extends User.Builder {

        @Override
        public Renter build() {
            return new Renter(this);
        }
    }
}
