package listings;

import java.util.Objects;

/**
 * Represents an address for a {@link Listing} with building, street, city, county and postcode.
 */
public class Address {

    private final String building;
    private final String street;
    private final String city;
    private final String county;
    private final String postCode;

    /**
     * Constructs an Address instance.
     *
     * @param building the building name or number
     * @param street the street name
     * @param city the city name
     * @param county the county name
     * @param postCode the postcode
     * @throws NullPointerException if any argument is null
     */
    public Address(String building, String street, String city, String county, String postCode) {
        this.building = Objects.requireNonNull(building, "Building cannot be null");
        this.street = Objects.requireNonNull(street, "Street cannot be null");
        this.city = Objects.requireNonNull(city, "City cannot be null");
        this.county = Objects.requireNonNull(county, "County cannot be null");
        this.postCode = Objects.requireNonNull(postCode, "PostCode cannot be null");
    }


    /** @return the building name or number */
    public String getBuilding() {
        return building;
    }

    /** @return the street name */
    public String getStreet() {
        return street;
    }

    /** @return the city name */
    public String getCity() {
        return city;
    }

    /** @return the county name */
    public String getCounty() {
        return county;
    }

    /** @return the postcode */
    public String getPostCode() {
        return postCode;
    }

    /**
     * Returns a string representation of the address.
     *
     * @return address as a single string
     */
    @Override
    public String toString() {

        return building + ", " +
                street + ", " +
                city + ", " +
                county + ", " +
                postCode;
    }
}
