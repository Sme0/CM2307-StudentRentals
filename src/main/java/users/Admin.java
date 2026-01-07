package users;

/**
 * Represents a admin user in the system.
 * Admins can book listings and manage users, but cannot publush listings.
 */
public class Admin extends User {

    protected Admin(Builder builder) {
        super(builder);
    }

    @Override
    public UserRole getRole() {
        return UserRole.ADMIN;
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
        return true;
    }

    /**
     * Builder class for constructing {@link Admin} instances.
     */
    public static class Builder extends User.Builder {

        @Override
        public Admin build() {
            return new Admin(this);
        }
    }
}
