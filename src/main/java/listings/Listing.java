package listings;

import java.util.HashSet;
import java.util.Set;

public class Listing {

    private final String listingID;
    private final String landlordID;
    private String title;
    private final Address address;
    private float pricePerDay;
    private Set<String> amenities;
    private Set<String> houseRules;
    private int maxGuests;
    private int minStayDays;
    private int maxStayDays;
    private final AvailabilityCalendar availabilityCalendar;
    private boolean isApproved;

    private Listing(Builder builder) {
        this.listingID = builder.listingID;
        this.landlordID = builder.landlordID;
        this.title = builder.title;
        this.address = builder.address;
        this.pricePerDay = builder.pricePerDay;
        this.amenities = new HashSet<>(builder.amenities);
        this.houseRules = new HashSet<>(builder.houseRules);
        this.maxGuests = builder.maxGuests;
        this.minStayDays = builder.minStayDays;
        this.maxStayDays = builder.maxStayDays;
        this.availabilityCalendar = builder.availabilityCalendar;
        this.isApproved = builder.isApproved;
    }

    // Getters

    public String getListingID() {
        return listingID;
    }

    public String getLandlordID() {
        return landlordID;
    }

    public String getTitle() {
        return title;
    }

    public Address getAddress() {return address;}

    public float getPricePerDay() {
        return pricePerDay;
    }

    public Set<String> getAmenities() {
        return Set.copyOf(amenities);
    }

    public Set<String> getHouseRules() {
        return Set.copyOf(houseRules);
    }

    public int getMaxGuests() {
        return maxGuests;
    }

    public int getMinStayDays() {
        return minStayDays;
    }

    public int getMaxStayDays() {
        return maxStayDays;
    }

    public AvailabilityCalendar getAvailabilityCalendar() {
        return availabilityCalendar;
    }

    public boolean isApproved() {
        return isApproved;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or blank");
        }
        this.title = title;
    }

    public void setPricePerDay(float pricePerDay) {
        if (pricePerDay < 0) {
            throw new IllegalArgumentException("Price per day cannot be negative");
        }
        this.pricePerDay = pricePerDay;
    }

    public void addAmenity(String amenity) {
        if (amenity == null || amenity.isBlank()) {
            throw new IllegalArgumentException("Amenity cannot be null or blank");
        }
        amenities.add(amenity);
    }

    public void removeAmenity(String amenity) {
        amenities.remove(amenity);
    }

    public void addHouseRule(String houseRule) {
        if (houseRule == null || houseRule.isBlank()) {
            throw new IllegalArgumentException("House rule cannot be null or blank");
        }
        houseRules.add(houseRule);
    }

    public void removeHouseRule(String houseRule) {
        houseRules.remove(houseRule);
    }

    public void setMaxGuests(int maxGuests) {
        if (maxGuests < 1) {
            throw new IllegalArgumentException("Max guests cannot be less than 1");
        }
        this.maxGuests = maxGuests;
    }

    public void setMinStayDays(int minStayDays) {
        if (minStayDays < 1 || minStayDays > maxStayDays) {
            throw new IllegalArgumentException("Min stay days is invalid");
        }
        this.minStayDays = minStayDays;
    }

    public void setMaxStayDays(int maxStayDays) {
        if (maxStayDays < minStayDays) {
            throw new IllegalArgumentException("Max stay days is invalid");
        }
        this.maxStayDays = maxStayDays;
    }

    public void approve() {
        isApproved = true;
    }

    public static class Builder {
        private String listingID;
        private String landlordID;
        private String title;
        private Address address;
        private float pricePerDay;
        private Set<String> amenities = new HashSet<>();
        private Set<String> houseRules = new HashSet<>();
        private int maxGuests = 1;
        private int minStayDays = 1;
        private int maxStayDays = 365;
        private final AvailabilityCalendar availabilityCalendar = new AvailabilityCalendar();
        private boolean isApproved = false;

        public Builder listingID(String listingID) {
            this.listingID = listingID;
            return this;
        }

        public Builder landlordID(String landlordID) {
            this.landlordID = landlordID;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder address(Address address) {
            this.address = address;
            return this;
        }

        public Builder pricePerDay(float pricePerDay) {
            this.pricePerDay = pricePerDay;
            return this;
        }

        public Builder amenities(Set<String> amenities) {
            this.amenities = amenities;
            return this;
        }

        public Builder houseRules(Set<String> houseRules) {
            this.houseRules = houseRules;
            return this;
        }

        public Builder maxGuests(int maxGuests) {
            this.maxGuests = maxGuests;
            return this;
        }

        public Builder minStayDays(int minStayDays) {
            this.minStayDays = minStayDays;
            return this;
        }

        public Builder maxStayDays(int maxStayDays) {
            this.maxStayDays = maxStayDays;
            return this;
        }

        public Builder approved(boolean approved) {
            this.isApproved = approved;
            return this;
        }

        public Listing build() {
            if (listingID == null || landlordID == null) {
                throw new IllegalArgumentException("listingID and landlordID must not be null");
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
