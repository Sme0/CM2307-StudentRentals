package users;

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

    public static class Builder extends User.Builder {

        @Override
        public Admin build() {
            return new Admin(this);
        }
    }
}
