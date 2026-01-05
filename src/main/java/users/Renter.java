package users;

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

    public static class Builder extends User.Builder {

        @Override
        public Renter build() {
            return new Renter(this);
        }
    }
}
