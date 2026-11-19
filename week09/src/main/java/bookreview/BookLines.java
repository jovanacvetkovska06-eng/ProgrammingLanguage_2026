package bookreview;

// Task 3: one book as one line of text, and back.
// Format: kind;title;author;genre;year;size
// Examples: printed;Emma;Jane Austen;Classic;1815;474
//           ebook;Dune;Frank Herbert;Science fiction;1965;1.4
//           audio;Persuasion;Jane Austen;Classic;1817;510
public final class BookLines {

    private BookLines() {
    }

    // The kind is book.format(). The size is the pages, the megabytes or the minutes.
    public static String toLine(Book book) {
        String size;
        if(book instanceof PrintedBook printed){
            size = String.valueOf(printed.getPages());
        } else if (book instanceof EBook eBook) {
            size = String.valueOf(eBook.getMegabytes());
        } else if (book instanceof AudioBook audioBook) {
            size = String.valueOf(audioBook.getMinutes());
        }else{
            throw new IllegalArgumentException("Unknow format");
        }

        return book.format() + ";" + book.getTitle() + ";" + book.getAuthor() + ";" + book.getGenre() + ";" + book.getYear() + ";" + size;
    }

    // Split at ";". Not exactly 6 parts: throw an IllegalArgumentException.
    // Unknown kind: throw an IllegalArgumentException. Create the right subclass.
    public static Book fromLine(String line) {
        String[] p = line.split(";");
        if(p.length != 6){
            throw new IllegalArgumentException("Expecting 6 but found " + p.length);
        }
        int year = Integer.parseInt(p[4]);
        return switch (p[5]){
            case "printed" -> new PrintedBook(p[1], p[2], p[3], year, Integer.parseInt(p[5]));
            case "eBook" -> new EBook(p[1], p[2], p[3], year, Double.parseDouble(p[5]));
            case "audio" -> new AudioBook(p[1], p[2], p[3], year, Integer.parseInt(p[5]));
            default -> throw new IllegalArgumentException("Unknown format");
        };

    }
}
