package listings.filtering.decorators;

import listings.Listing;
import listings.filtering.ListingSearcher;

import java.util.List;
import java.util.stream.Collectors;

public class PriceRangeFilter extends SearcherDecorator {

    private final double minPrice;
    private final double maxPrice;

    public PriceRangeFilter(ListingSearcher wrapped, double minPrice, double maxPrice) {
        super(wrapped);
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
    }

    @Override
    public List<Listing> search(List<Listing> listings) {
        List<Listing> results = super.search(listings);
        return results.stream()
                .filter(listing -> listing.getPricePerDay() >= minPrice &&
                        listing.getPricePerDay() <= maxPrice)
                .toList();
    }
}
