package users;

public class Landlord extends User {

    private String bio;

    protected Landlord(Builder builder) {
        super(builder);
        this.bio = builder.bio;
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
        return true;
    }

    @Override
    public boolean canManageUsers() {
        return false;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public boolean isProfileComplete() {
        return bio != null && !bio.isEmpty();
    }

    public static class Builder extends User.Builder {

        private String bio;

        public Builder bio(String bio) {
            this.bio = bio;
            return this;
        }

        @Override
        public User build() {
            return new Landlord(this);
        }
    }
}
