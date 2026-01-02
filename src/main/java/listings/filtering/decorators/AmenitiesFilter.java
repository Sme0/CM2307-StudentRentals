package listings.filtering.decorators;

import listings.Listing;
import listings.filtering.ListingSearcher;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AmenitiesFilter extends SearcherDecorator {

    private Set<String> requiredAmenities;

    public AmenitiesFilter(ListingSearcher wrapped, Set<String> requiredAmenities) {
        super(wrapped);
        this.requiredAmenities = requiredAmenities;
    }

    @Override
    public List<Listing> search(List<Listing> listings) {
        List<Listing> results = super.search(listings);
        return results.stream()
                .filter(listing -> listing.getAmenities().containsAll(requiredAmenities))
                .collect(Collectors.toList());
    }
}
