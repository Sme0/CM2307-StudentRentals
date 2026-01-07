package users;

import java.util.Objects;

/**
 * Abstract base class representing a user in the system.
 * Provides common attributes and method for all user types.
 * Subclass must implement role-specific behaviour.
 */
public abstract class User {

    private final String userID;
    private String emailAddress;
    private String password;
    private String firstName;
    private String lastName;
    private String phoneNumber;

    /**
     * Constructs a User from the provided Builder.
     *
     * @param builder the builder containing user data
     * @throws NullPointerException if any mandatory field is null
     */
    protected User(Builder builder) {

        // Mandatory Fields
        this.userID = Objects.requireNonNull(builder.userID, "ID must not be null");
        this.emailAddress = Objects.requireNonNull(builder.emailAddress, "Email address must not be null");
        this.password = Objects.requireNonNull(builder.password, "Password must not be null");
        this.firstName = Objects.requireNonNull(builder.firstName, "First name must not be null");
        this.lastName = Objects.requireNonNull(builder.lastName, "Last name must not be null");

        // Optional Fields
        this.phoneNumber = builder.phoneNumber;
    }


    /**
     * Returns the full name of the user.
     *
     * @return the user's full name
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Returns the role of the user.
     *
     * @return the user's role
     */
    public abstract UserRole getRole();

    /**
     * Checks if the user can publish listings.
     *
     * @return true if the user can publish listings, false otherwise
     */
    public abstract boolean canPublishListing();

    /**
     * Checks if the user can book listings.
     *
     * @return true if the user can book listings, false otherwise
     */
    public abstract boolean canBookListing();

    /**
     * Checks if the user can manage other users.
     *
     * @return true if the user can manage users, false otherwise
     */
    public abstract boolean canManageUsers();

    /**
     * Returns the unique user ID.
     *
     * @return the user ID
     */
    public String getUserID() {
        return userID;
    }

    /**
     * Returns the user's email address.
     *
     * @return the email address
     */
    public String getEmailAddress() {
        return emailAddress;
    }

    /**
     * Returns the user's password.
     *
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the user's password.
     *
     * @param password the new password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Returns the user's first name.
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the user's first name.
     *
     * @param firstName the new first name
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Returns the user's last name.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the user's last name.
     *
     * @param lastName the new last name
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Returns the user's phone number.
     *
     * @return the phone number, or null if not set
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the user's phone number.
     *
     * @param phoneNumber the new phone number
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Sets the user's email address internally.
     * Intended for internal use only.
     *
     * @param emailAddress the new email address
     */
    public void setEmailInternal(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    /**
     * Abstract builder class for constructing User instances.
     * Provides methods for setting user fields and building the user object.
     */
    public abstract static class Builder {

        private String userID;
        private String firstName;
        private String lastName;
        private String emailAddress;
        private String password;
        private String phoneNumber;

        /**
         * Sets the user ID.
         *
         * @param userID the user ID
         * @return the builder instance
         */
        public Builder userID(String userID) {
            this.userID = userID;
            return this;
        }

        /**
         * Sets the first name.
         *
         * @param firstName the first name
         * @return the builder instance
         */
        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        /**
         * Sets the last name.
         *
         * @param lastName the last name
         * @return the builder instance
         */
        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        /**
         * Sets the email address.
         *
         * @param emailAddress the email address
         * @return the builder instance
         */
        public Builder emailAddress(String emailAddress) {
            this.emailAddress = emailAddress;
            return this;
        }

        /**
         * Sets the password.
         *
         * @param password the password
         * @return the builder instance
         */
        public Builder password(String password) {
            this.password = password;
            return this;
        }

        /**
         * Sets the phone number.
         *
         * @param phoneNumber the phone number
         * @return the builder instance
         */
        public Builder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        /**
         * Builds and returns the User instance.
         *
         * @return the constructed User
         */
        public abstract User build();

    }
}

