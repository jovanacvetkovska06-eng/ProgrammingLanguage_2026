package bookreview;

import java.util.ArrayList;
import java.util.List;

// Task 2: the books live in a List.
// Read BookRepository first: every method there says exactly what it must do.
public class InMemoryBookRepository implements BookRepository {
    private final List<Book> books = new ArrayList<>();

    @Override
    public boolean add(Book book) {
        if(books.contains(book)) {
            return false;
        }
        books.add(book);
        return true;
    }

    @Override
    public Book findById(int id) {
        for(Book book : books){
            if(book.getId() == id){
                return book;
            }
        }
        return null;
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    @Override
    public List<Book> findByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for(Book book : books){
            if(book.getAuthor().equals(author)){
                result.add(book);
            }
        }
        return result;
    }

    @Override
    public int count() {
        return books.size();
    }
}
