package listings.filtering.decorators;

import listings.Listing;
import listings.filtering.ListingSearcher;

import java.util.List;

/**
 * Abstract decorator class for {@link ListingSearcher}
 *
 * This class allows additional filtering criteria to be adding to an existing {@link ListingSearcher}
 * by wrapping it.
 */
public abstract class SearcherDecorator implements ListingSearcher {

    protected ListingSearcher wrapped;

    /**
     * Constructs a new SearcherDecorator that wraps the specified {@link ListingSearcher}.
     * }
     * @param wrapped the {@link ListingSearcher} to wrap.
     */
    public SearcherDecorator(ListingSearcher wrapped) {
        this.wrapped = wrapped;
    }

    /**
     * Delegates the search operation to the wrapped {@link ListingSearcher}.
     *
     * @param listings the list of {@link Listing} to filter through
     * @return the result of the wrapped searcher's filtering
     */
    @Override
    public List<Listing> search(List<Listing> listings) {
        return wrapped.search(listings);
    }
}
