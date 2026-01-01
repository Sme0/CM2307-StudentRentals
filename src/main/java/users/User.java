package users;

import java.util.Objects;

public abstract class User {

    private final String userID;
    private String emailAddress;
    private String passwordHash;
    private String firstName;
    private String lastName;
    private String phoneNumber;

    protected User(Builder builder) {

        // Mandatory Fields
        this.userID = Objects.requireNonNull(builder.userID, "ID must not be null");
        this.emailAddress = Objects.requireNonNull(builder.emailAddress, "Email address must not be null");
        this.passwordHash = Objects.requireNonNull(builder.passwordHash, "Password must not be null");
        this.firstName = Objects.requireNonNull(builder.firstName, "First name must not be null");
        this.lastName = Objects.requireNonNull(builder.lastName, "Last name must not be null");

        // Optional Fields
        this.phoneNumber = builder.phoneNumber;
    }

    public String getFullName() {
        //TODO: Capitalise first letters
        return firstName + " " + lastName;
    }

    public abstract UserRole getRole();

    public abstract boolean canPublishListing();

    public abstract boolean canBookListing();

    public abstract boolean canManageUsers();

    public String getUserID() {
        return userID;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmailInternal(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public abstract static class Builder {

        private String userID;
        private String firstName;
        private String lastName;
        private String emailAddress;
        private String passwordHash;
        private String phoneNumber;

        public Builder userID(String userID) {
            this.userID = userID;
            return this;
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder emailAddress(String emailAddress) {
            this.emailAddress = emailAddress;
            return this;
        }

        public Builder passwordHash(String passwordHash) {
            this.passwordHash = passwordHash;
            return this;
        }

        public Builder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public abstract User build();

    }
}

