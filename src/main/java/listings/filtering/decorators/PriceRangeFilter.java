package listings.filtering.decorators;

import listings.Listing;
import listings.filtering.ListingSearcher;
import java.util.List;

/**
 * Decorator that filters listings by a price range.
 */
public class PriceRangeFilter extends SearcherDecorator {

    private final double minPrice;
    private final double maxPrice;

    /**
     * Constructs a PriceRangeFilter instance.
     *
     * @param wrapped the {@link ListingSearcher} to decorate.
     * @param minPrice the minimum price (inclusive)
     * @param maxPrice the maximum price (inclusive)
     */
    public PriceRangeFilter(ListingSearcher wrapped, double minPrice, double maxPrice) {
        super(wrapped);
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
    }

    /**
     * Returns listings within the specified price range.
     *
     * @param listings the list of {@link Listing} to filter through
     * @return filtered list of {@link Listing}.
     */
    @Override
    public List<Listing> search(List<Listing> listings) {
        List<Listing> results = super.search(listings);
        return results.stream()
                .filter(listing -> listing.getPricePerDay() >= minPrice &&
                        listing.getPricePerDay() <= maxPrice)
                .toList();
    }
}
