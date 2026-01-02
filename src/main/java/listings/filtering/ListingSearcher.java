package listings.filtering;

import listings.Listing;

import java.util.List;

public interface ListingSearcher {
    List<Listing> search(List<Listing> listings);
}
