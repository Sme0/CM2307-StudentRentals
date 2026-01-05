package listings;

import users.Landlord;

import java.util.HashSet;
import java.util.Set;

public class Listing {

    private final String listingID;
    private final Landlord landlord;
    private String title;
    private final Address address;
    private double pricePerDay;
    private final Set<String> amenities;
    private int maxGuests;
    private int minStayDays;
    private int maxStayDays;
    private final AvailabilityCalendar availabilityCalendar;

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

    // Getters

    public String getListingID() {
        return listingID;
    }

    public Landlord getLandlord() {
        return landlord;
    }

    public String getTitle() {
        return title;
    }

    public Address getAddress() {return address;}

    public double getPricePerDay() {
        return pricePerDay;
    }

    public Set<String> getAmenities() {
        return Set.copyOf(amenities);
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

    public static class Builder {
        private String listingID;
        private Landlord landlord;
        private String title;
        private Address address;
        private double pricePerDay;
        private Set<String> amenities = new HashSet<>();
        private int maxGuests = 1;
        private int minStayDays = 1;
        private int maxStayDays = 365;
        private final AvailabilityCalendar availabilityCalendar = new AvailabilityCalendar();

        public Builder listingID(String listingID) {
            this.listingID = listingID;
            return this;
        }

        public Builder landlord(Landlord landlord) {
            this.landlord = landlord;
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

        public Builder pricePerDay(double pricePerDay) {
            this.pricePerDay = pricePerDay;
            return this;
        }

        public Builder amenities(Set<String> amenities) {
            this.amenities = amenities;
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
