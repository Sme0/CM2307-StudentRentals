package listings.filtering.decorators;

import listings.Listing;
import listings.filtering.ListingSearcher;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Decorator that filters listings by city.
 */
public class LocationFilter extends SearcherDecorator {

    private final String city;

    /**
     * Constructs a LocationFilter instance.
     *
     * @param wrapped the {@link ListingSearcher} to decorate
     * @param city the city to filter listings by
     */
    public LocationFilter(ListingSearcher wrapped, String city) {
        super(wrapped);
        this.city = city;
    }

    /**
     * Returns listings located in a specific city.
     *
     * @param listings the list of {@link Listing} to filter through
     * @return filtered list of {@link Listing}.
     */
    @Override
    public List<Listing> search(List<Listing> listings) {
        List<Listing> results = wrapped.search(listings);
        return results.stream()
                .filter(listing -> listing.getAddress().getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }
}
