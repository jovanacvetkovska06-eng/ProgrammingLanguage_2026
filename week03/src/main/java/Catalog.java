// Task 5. The first runnable program of the Book Review Platform.
// Optional program argument: a genre, for example  Classic
//
// Expected output when started with the argument Classic:
//   Books on the shelf: 4
//   #1 Dune by Frank Herbert (1965), Science fiction
//   #2 Emma by Jane Austen (1815), Classic
//   #3 Neuromancer by William Gibson (1984), Science fiction
//   #4 Jane Eyre by Charlotte Bronte (1847), Classic
//   Oldest: #2 Emma by Jane Austen (1815), Classic
//   Classic: 2
public class Catalog {
    public static void main(String[] args) {
        Book[] shelf = new Book[6];
        System.out.println("test");
        shelf[0] = new Book("Title 1", "Author 1", "Science Fiction", 1890);
        shelf[1] = new Book("Title 2", "Author 2", "Science Fiction", 1890);
        shelf[2] = new Book("Title 3", "Author 3", "Something else", 2026);
        shelf[3] = new Book("Title 4", "Author 4", "Science Fiction", 2021);
        shelf[4] = new Book("Title 5", "Author 5", "Science Fiction", 1456);
        shelf[5] = new Book("Title 6", "Author 6", "Science Fiction", 1890);

        for(Book book : shelf){
            System.out.println(book);
        }

        System.out.println("Current num of books: " + CatalogTools.countBooks(shelf));
        System.out.println("Oldest: " + CatalogTools.oldest(shelf));
        if(args.length > 0){
            String catalog = args[0];
            System.out.println("Number of books from genre " + catalog + ": " + CatalogTools.countByGenre(shelf, catalog));
        }
        // TODO 1: put the four books from the expected output into the shelf
        // TODO 2: print how many books are on the shelf (use CatalogTools)
        // TODO 3: print every book. Careful: two places are empty
        // TODO 4: print the oldest book
        // TODO 5: if there is a program argument, treat it as a genre and print its count
    }
}
