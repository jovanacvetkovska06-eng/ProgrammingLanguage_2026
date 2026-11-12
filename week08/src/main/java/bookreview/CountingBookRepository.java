package bookreview;

import java.util.List;

public class CountingBookRepository implements BookRepository {
    private final BookRepository inner;
    private int count = 0;

    public CountingBookRepository(BookRepository inner) {
        this.inner = inner;
    }


    @Override
    public boolean add(Book book) {
        inner.add(book);
        return true;
    }

    @Override
    public Book findById(int id) {
        count++;
        return inner.findById(id);
    }

    @Override
    public List<Book> findAll() {
        return List.of();
    }

    @Override
    public List<Book> findByAuthor(String author) {
        count++;
        return inner.findByAuthor(author);
    }

    @Override
    public int count() {
        return inner.count();
    }
}
