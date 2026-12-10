package bookreview;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

// Week 12, task 3: imports many books at the same time, with a pool of threads.
// Each line has the format of week 9: kind;title;author;genre;year;size
public class BookImporter {
    private final BookRepository repository;
    private final int threads;

    // The repository must be safe for many threads, for example a SynchronizedBookRepository.
    public BookImporter(BookRepository repository, int threads) {
        this.repository = repository;
        this.threads = threads;
    }

    // TODO
    // 1. Create a pool: try (ExecutorService pool = Executors.newFixedThreadPool(threads)) { ... }
    // 2. For every line, submit a task that reads the line with BookLines.fromLine
    //    and adds the book to the repository. The task returns the boolean of add.
    //    Keep every Future<Boolean> in a list.
    // 3. Go through the futures. get() gives true (imported) or false (duplicate).
    //    A line that could not be read makes get() throw an ExecutionException: count it as failed.
    public ImportResult importAll(List<String> lines) throws InterruptedException {
        List<Future<Boolean>> results = new ArrayList<>();
        try (ExecutorService pool = Executors.newFixedThreadPool(threads)){
            for (String line : lines){
                results.add(pool.submit(() -> repository.add(BookLines.fromLine(line))));
            }
            int imported = 0;
            int duplicates = 0;
            int failed = 0;
            for(Future<Boolean> result : results){
                try{
                    if(result.get()){
                        imported++;
                    }else {
                        duplicates++;
                    }
                } catch (ExecutionException e) {
                    failed++;
                }

            }
            return new ImportResult(imported, duplicates, failed);
        }
    }
}
