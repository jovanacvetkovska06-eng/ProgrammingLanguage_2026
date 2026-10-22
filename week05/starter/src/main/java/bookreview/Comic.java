package bookreview;

public class Comic extends PrintedBook{
    private boolean colour;

    public Comic(String title, String author, int year, int pages, boolean colour) {
        super(title, author, "Comic", year, pages);
        this.colour = colour;
    }

    @Override
    public String format() {
        return "comic";
    }

    @Override
    public String sizeInfo() {
        if(colour){
            return super.sizeInfo() + ", colour";
        }
        else{
            return super.sizeInfo() + ", black and white";
        }
    }
}
