package bookreview;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Task 4: a repository that survives a restart.
// Keep the books in the InMemoryBookRepository below (composition) and write the file after every add.
public class FileBookRepository implements BookRepository {
    private final Path file;
    private final InMemoryBookRepository books = new InMemoryBookRepository();

    // TODO: if the file exists, read all lines and add BookLines.fromLine(line) for each line that is not blank.
    // Files.readAllLines throws IOException: catch it and throw new UncheckedIOException("Could not read " + file, e).
    public FileBookRepository(Path file) {
        this.file = file;
        if(Files.exists(file)){
            try{
                for(String line : Files.readAllLines(file)){
                    books.add(BookLines.fromLine(line));
                }
            }catch (IOException e){
                throw new UncheckedIOException("Can not read from file", e);
            }
        }
    }

    // TODO: add to books. Only if that worked, write the whole file again (a private method save()).
    @Override
    public boolean add(Book book) {
        boolean added = books.add(book);
        if(added){
            save();
        }
        return added; // TODO
    }

    private void save(){
        try(BufferedWriter out = Files.newBufferedWriter(file)){
            for(Book book : books.findAll()){
                out.write(BookLines.toLine(book));
                out.newLine();
            }
        }catch (IOException e){
            throw new UncheckedIOException("Can not write to file", e);
        }
    }
    // TODO: the other four methods pass the call on to books.
    @Override
    public Book findById(int id) {
        return books.findById(id); // TODO
    }

    @Override
    public List<Book> findAll() {
        return books.findAll(); // TODO
    }

    @Override
    public List<Book> findByAuthor(String author) {
        return books.findByAuthor(author); // TODO
    }

    @Override
    public int count() {
        return 0; // TODO
    }
}
