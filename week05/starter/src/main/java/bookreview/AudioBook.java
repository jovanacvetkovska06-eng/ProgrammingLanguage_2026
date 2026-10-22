package bookreview;

// A book that is read to you.
// Task 2: finish this class. Use PrintedBook, which you wrote in Task 1, as your model.
public class AudioBook extends Book {
    // TODO: a private field for the minutes
    private int minutes;

    public AudioBook(String title, String author, String genre, int year, int minutes) {
        super(title, author, genre, year);
        this.minutes = minutes;
    }

    public int getMinutes() {

        return minutes; // TODO
    }

    // TODO: override format() so that it returns "audio"
    // TODO: override sizeInfo() so that it returns for example "1260 min"
    // Do not forget @Override.

    @Override
    public String format() {
        return "audio";
    }

    @Override
    public String sizeInfo() {
        return minutes + "min";
    }
}
