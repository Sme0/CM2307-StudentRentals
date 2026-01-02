package listings.filtering.decorators;

import listings.Address;
import listings.Listing;
import listings.filtering.ListingSearcher;

import java.util.List;
import java.util.stream.Collectors;

public class LocationFilter extends SearcherDecorator {

    private String city;

    public LocationFilter(ListingSearcher wrapped, String city) {
        super(wrapped);
        this.city = city;
    }

    @Override
    public List<Listing> search(List<Listing> listings) {
        List<Listing> results = wrapped.search(listings);
        return results.stream()
                .filter(listing -> listing.getAddress().getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }
}
