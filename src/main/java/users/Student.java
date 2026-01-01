package users;

public class Student extends User {

    protected Student(Builder builder) {
        super(builder);
    }

    @Override
    public UserRole getRole() {
        return UserRole.STUDENT;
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
        public User build() {
            return new Student(this);
        }
    }
}
