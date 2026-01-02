package listings.filtering.decorators;

import listings.Listing;
import listings.filtering.ListingSearcher;

import java.util.List;

public abstract class SearcherDecorator implements ListingSearcher {

    protected ListingSearcher wrapped;

    public SearcherDecorator(ListingSearcher wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public List<Listing> search(List<Listing> listings) {
        return wrapped.search(listings);
    }
}
