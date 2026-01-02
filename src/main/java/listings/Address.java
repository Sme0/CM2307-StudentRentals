package listings;

import java.util.Objects;

public class Address {

    private final String building;
    private final String street;
    private final String city;
    private final String county;
    private final String postCode;

    public Address(String building, String street, String city, String country, String postCode) {
        this.building = Objects.requireNonNull(building, "Building cannot be null");
        this.street = Objects.requireNonNull(street, "Street cannot be null");
        this.city = Objects.requireNonNull(city, "City cannot be null");
        this.county = Objects.requireNonNull(country, "County cannot be null");
        this.postCode = Objects.requireNonNull(postCode, "PostCode cannot be null");
    }

    public String getBuilding() {
        return building;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getCounty() {
        return county;
    }

    public String getPostCode() {
        return postCode;
    }

    @Override
    public String toString() {

        return building + ", " +
                street + ", " +
                city + ", " +
                county + ", " +
                postCode;
    }
}
