package users;

public class Landlord extends User {

    protected Landlord(Builder builder) {
        super(builder);
    }

    @Override
    public UserRole getRole() {
        return UserRole.LANDLORD;
    }

    @Override
    public boolean canPublishListing() {
        return true;
    }

    @Override
    public boolean canBookListing() {
        return false;
    }

    @Override
    public boolean canManageUsers() {
        return false;
    }

    public static class Builder extends User.Builder {

        @Override
        public Landlord build() {
            return new Landlord(this);
        }
    }
}
