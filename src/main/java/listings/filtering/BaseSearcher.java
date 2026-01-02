package listings.filtering;

import listings.Listing;

import java.util.ArrayList;
import java.util.List;

public class BaseSearcher implements ListingSearcher {

    @Override
    public List<Listing> search(List<Listing> listings) {
        return new ArrayList<>(listings);
    }
}
