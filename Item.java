public class Item {
    private String title;
    private String author;
    private int year;
    private boolean available;

    public Item(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isAvailable() { return available; }

    public void borrowItem() {
        if (available) {
            available = false;
            System.out.println(title + " выдан.");
        } else {
            System.out.println(title + " уже занят.");
        }
    }

    public void returnItem() {
        if (!available) {
            available = true;
            System.out.println(title + " возвращен.");
        } else {
            System.out.println(title + " уже доступен.");
        }
    }

    @Override
    public String toString() {
        return "Название: " + title + ", Автор: " + author + ", Год: " + year +
               ", Доступен: " + (available ? "Да" : "Нет");
    }
}