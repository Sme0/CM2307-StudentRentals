package listings;

import users.User;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a property listing alongside details such as its address, price and availability.
 */
public class Listing {

    private final String listingID;
    private final User landlord;
    private String title;
    private final Address address;
    private double pricePerDay;
    private final Set<String> amenities;
    private int maxGuests;
    private int minStayDays;
    private int maxStayDays;
    private final AvailabilityCalendar availabilityCalendar;

    /**
     * Constructs a Listing from a {@link Builder}.
     *
     * @param builder the Builder containing listing details
     */
    private Listing(Builder builder) {
        this.listingID = builder.listingID;
        this.landlord = builder.landlord;
        this.title = builder.title;
        this.address = builder.address;
        this.pricePerDay = builder.pricePerDay;
        this.amenities = new HashSet<>(builder.amenities);
        this.maxGuests = builder.maxGuests;
        this.minStayDays = builder.minStayDays;
        this.maxStayDays = builder.maxStayDays;
        this.availabilityCalendar = builder.availabilityCalendar;
    }


    /** @return unique listing ID */
    public String getListingID() {
        return listingID;
    }

    /** @return landlord of the listing */
    public User getLandlord() {
        return landlord;
    }

    /** @return title of the listing */
    public String getTitle() {
        return title;
    }

    /** @return address of the listing */
    public Address getAddress() {return address;}

    /** @return price per day */
    public double getPricePerDay() {
        return pricePerDay;
    }

    /** @return unmodifiable set of amenities */
    public Set<String> getAmenities() {
        return Set.copyOf(amenities);
    }

    /** @return maximum number of guests allowed */
    public int getMaxGuests() {
        return maxGuests;
    }

    /** @return minimum number of stay days */
    public int getMinStayDays() {
        return minStayDays;
    }


    /** @return maximum number of stay days */
    public int getMaxStayDays() {
        return maxStayDays;
    }

    /** @return availability calendar for the listing */
    public AvailabilityCalendar getAvailabilityCalendar() {
        return availabilityCalendar;
    }

    /**
     * Sets the title of the listing.
     *
     * @param title the new title
     * @throws IllegalArgumentException if the title is null or blank
     */
    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or blank");
        }
        this.title = title;
    }

    /**
     * Sets the price per day for the listing.
     *
     * @param pricePerDay the new price per day
     * @throws IllegalArgumentException if the price is negative
     */
    public void setPricePerDay(double pricePerDay) {
        if (pricePerDay < 0) {
            throw new IllegalArgumentException("Price per day cannot be negative");
        }
        this.pricePerDay = Math.round(pricePerDay * 100.0) / 100.0;
    }

    /**
     * Adds an amenity to the listing.
     *
     * @param amenity the amenity to add
     * @throws IllegalArgumentException if the amenity is null or blank
     */
    public void addAmenity(String amenity) {
        if (amenity == null || amenity.isBlank()) {
            throw new IllegalArgumentException("Amenity cannot be null or blank");
        }
        amenities.add(amenity.toLowerCase());
    }

    /**
     * Removes an amenity from the listing.
     *
     * @param amenity the amenity to be removed
     */
    public void removeAmenity(String amenity) {
        amenities.remove(amenity.toLowerCase());
    }

    /**
     * Sets the maximum number of guests allowed.
     *
     * @param maxGuests the new maximum number of guests
     * @throws IllegalArgumentException if maxGuests < 1
     */
    public void setMaxGuests(int maxGuests) {
        if (maxGuests < 1) {
            throw new IllegalArgumentException("Max guests cannot be less than 1");
        }
        this.maxGuests = maxGuests;
    }

    /**
     * Sets the minimum number of stay days.
     *
     * @param minStayDays the new minimum number of stay days
     * @throws IllegalArgumentException if minStayDays is invalid
     */
    public void setMinStayDays(int minStayDays) {
        if (minStayDays < 1 || minStayDays > maxStayDays) {
            throw new IllegalArgumentException("Min stay days is invalid");
        }
        this.minStayDays = minStayDays;
    }

    /**
     * Sets the maximum number of stay days.
     *
     * @param maxStayDays the new maximum number of stay days
     * @throws IllegalArgumentException if maxStayDays is invalid
     */
    public void setMaxStayDays(int maxStayDays) {
        if (maxStayDays < minStayDays) {
            throw new IllegalArgumentException("Max stay days is invalid");
        }
        this.maxStayDays = maxStayDays;
    }

    /**
     * Returns a formatted string of amenities, seperated by commas.
     *
     * @return formatted amenities string
     */
    public String getAmenitiesFormatted() {
        if (amenities.isEmpty()) {
            return "";
        }
        return String.join(", ", amenities);
    }

    /**
     * Builder class for constructing {@link Listing} instances.
     */
    public static class Builder {
        private String listingID;
        private User landlord;
        private String title;
        private Address address;
        private double pricePerDay;
        private Set<String> amenities = new HashSet<>();
        private int maxGuests = 1;
        private int minStayDays = 1;
        private int maxStayDays = 365;
        private final AvailabilityCalendar availabilityCalendar = new AvailabilityCalendar();

        /**
         * Sets the listing ID.
         *
         * @param listingID the unique identifier
         * @return this builder
         */
        public Builder listingID(String listingID) {
            this.listingID = listingID;
            return this;
        }

        /**
         * Sets the landlord
         * .
         * @param landlord the landlord user
         * @return this builder
         */
        public Builder landlord(User landlord) {
            this.landlord = landlord;
            return this;
        }


        /**
         * Sets the title of the listing.
         *
         * @param title the title
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * Sets the address of the listing.
         *
         * @param address the address
         * @return this builder
         */
        public Builder address(Address address) {
            this.address = address;
            return this;
        }


        /**
         * Sets the price per day.
         *
         * @param pricePerDay the price
         * @return this builder
         */
        public Builder pricePerDay(double pricePerDay) {
            this.pricePerDay = pricePerDay;
            return this;
        }

        /**
         * Sets the amenities.
         *
         * @param amenities the set of amenities
         * @return this builder
         */
        public Builder amenities(Set<String> amenities) {
            this.amenities = amenities;
            return this;
        }

        /**
         * Sets the maximum number of guests.
         *
         * @param maxGuests the maximum number of guests
         * @return this builder
         */
        public Builder maxGuests(int maxGuests) {
            this.maxGuests = maxGuests;
            return this;
        }

        /**
         * Sets the minimum number of stay days.
         *
         * @param minStayDays the minimum stay days
         * @return this builder
         */
        public Builder minStayDays(int minStayDays) {
            this.minStayDays = minStayDays;
            return this;
        }

        /**
         * Sets the maximum number of stay days.
         *
         * @param maxStayDays the maximum stay days
         * @return this builder
         */
        public Builder maxStayDays(int maxStayDays) {
            this.maxStayDays = maxStayDays;
            return this;
        }

        /**
         * Builds and returns a {@link Listing} instance.
         *
         * @return new {@link Listing}
         * @throws IllegalArgumentException if required fields are missing or invalid
         */
        public Listing build() {
            if (listingID == null || landlord == null) {
                throw new IllegalArgumentException("listingID and landlord must not be null");
            }
            if(minStayDays < 1 || minStayDays > maxStayDays) {
                throw new IllegalArgumentException("minStayDays must be between 1 and maxStayDays");
            }
            if (pricePerDay <= 0) {
                throw new IllegalArgumentException("pricePerDay must be greater than 0");
            }
            if (maxGuests < 1) {
                throw new IllegalArgumentException("maxGuests must be at least 1");
            }

            return new Listing(this);
        }
    }

}
