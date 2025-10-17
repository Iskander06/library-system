public class Book extends Item {
    private int pageCount;
    private String genre;

    public Book(String title, String author, int year, int pageCount, String genre) {
        super(title, author, year);
        if (pageCount <= 0) throw new IllegalArgumentException("Некорректное количество страниц");
        this.pageCount = pageCount;
        this.genre = genre;
    }

    public int getPageCount() { return pageCount; }
    public String getGenre() { return genre; }

    @Override
    public String toString() {
        return super.toString() + ", Страниц: " + pageCount + ", Жанр: " + genre;
    }
}