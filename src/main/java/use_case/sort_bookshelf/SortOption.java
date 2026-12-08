package use_case.sort_bookshelf;

import java.util.Comparator;

import entity.Book;

/**
 * The ways the bookshelf can be sorted.
 * Each option is paired with the comparator (sorting strategy) that implements it,
 * so adding a new sort means adding a comparator class and one entry here.
 */
public enum SortOption {
    TITLE(new TitleComparator()),
    AUTHOR(new AuthorComparator()),
    RATING_HIGH_TO_LOW(new RatingComparator(true)),
    RATING_LOW_TO_HIGH(new RatingComparator(false)),
    DATE_NEWEST_FIRST(new DateAddedComparator(true)),
    DATE_OLDEST_FIRST(new DateAddedComparator(false));

    private final Comparator<Book> comparator;

    SortOption(Comparator<Book> comparator) {
        this.comparator = comparator;
    }

    /**
     * Returns the comparator that orders books for this sort option.
     * @return the comparator for this option
     */
    public Comparator<Book> getComparator() {
        return comparator;
    }
}
