package bookreview;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(int id) {
        super("No book with id " + id);
    }
}
