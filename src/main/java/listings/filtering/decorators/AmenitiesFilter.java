package listings.filtering.decorators;

import listings.Listing;
import listings.filtering.ListingSearcher;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Decorator that filters listings by required amenities
 */
public class AmenitiesFilter extends SearcherDecorator {

    private final Set<String> requiredAmenities;

    /**
     * Constructs an AmenitiesFilter instance.
     *
     * @param wrapped the {@link ListingSearcher} to decorate
     * @param requiredAmenities amenities listings must have
     */
    public AmenitiesFilter(ListingSearcher wrapped, Set<String> requiredAmenities) {
        super(wrapped);
        this.requiredAmenities = requiredAmenities.stream().map(String::toLowerCase).collect(Collectors.toSet());
    }

    /**
     * Returns listing containing all required amenities
     *
     * @param listings the list of {@link Listing} to filter through
     * @return list of {@link Listing} that contain all required amenities
     */
    @Override
    public List<Listing> search(List<Listing> listings) {
        List<Listing> results = super.search(listings);
        return results.stream()
                .filter(listing -> listing.getAmenities().containsAll(requiredAmenities))
                .toList();
    }
}
