package listings.filtering;

import listings.Listing;
import java.util.ArrayList;
import java.util.List;

/**
 * Basic implementation of the {@link ListingSearcher} interface.
 * This searcher returns a shallow copy of the listings without applying
 * any filtering criteria.
 */
public class BaseSearcher implements ListingSearcher {

    @Override
    public List<Listing> search(List<Listing> listings) {
        return new ArrayList<>(listings);
    }

}
