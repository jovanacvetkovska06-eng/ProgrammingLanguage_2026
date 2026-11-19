package bookreview;

public class InvalidRatingException extends Exception{
    public InvalidRatingException(int rating) {
        super("Rating must be from 1 to 5, was " + rating);
    }
}
