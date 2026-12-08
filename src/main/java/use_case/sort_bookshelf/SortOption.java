package use_case.sort_bookshelf;

/**
 * The ways the bookshelf can be sorted.
 */
public enum SortOption {
    /** By title, A to Z. */
    TITLE,
    /** By author, A to Z. */
    AUTHOR,
    /** By rating, highest first. */
    RATING_HIGH_TO_LOW,
    /** By rating, lowest first. */
    RATING_LOW_TO_HIGH,
    /** By date added, newest first. */
    DATE_NEWEST_FIRST,
    /** By date added, oldest first. */
    DATE_OLDEST_FIRST
}