// One book in the catalog of the Book Review Platform.
// Tasks 2 and 3: finish this class until BookTest is green.
public class Book {
    // Task 3: a static field that holds the id for the next new book, starting at 1

    // Task 2: private fields for id, title, author, genre and year

    private static int nextId = 1;
    private int id;
    private String title;
    private String author;
    private String genre;
    private int year;

    public Book(String title, String author, String genre, int year) {
        this.id = nextId;
        nextId++;
        if(title == null || title.isEmpty()){
            this.title = "Untitled";
        } else {
            this.title = title;
        }
        this.author = author;
        this.genre = genre;
        setYear(year);
    }


    // Task 3: how many books were created so far
    public static int getCreatedCount() {
        return nextId - 1;
    }

    public static int getNextId() {
        return nextId;
    }

    public static void setNextId(int nextId) {
        Book.nextId = nextId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getYear() {
        return year;
    }

    // Accepts only years from 1450 to 2100. Anything else is ignored.
    public void setYear(int year) {
        if(year >= 1450 && year <= 2100){
            this.year=year;
        }
    }

    // true when this book was published before the other book
    public boolean isOlderThan(Book other) {
        if(this.year < other.year){
            return true;
        } else{
            return false;
        }
    }

    // Format:  #1 Dune by Frank Herbert (1965), Science fiction

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                ", year=" + year +
                '}';
    }
}
