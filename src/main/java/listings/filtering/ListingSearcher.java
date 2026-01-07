package listings.filtering;

import listings.Listing;
import java.util.List;

/**
 * Interface for filtering a list of {@link Listing} objects.
 * Implementations define specific filtering criteria.
 */
public interface ListingSearcher {

    /**
     * Filters through the given list according to certain criteria.
     *
     * @param listings the list of {@link Listing} to filter through
     * @return a list of {@link Listing} objects that match the filter criteria.
     */
    List<Listing> search(List<Listing> listings);
}
