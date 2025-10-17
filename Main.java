public class Main {
    public static void main(String[] args) {
        Item[] library = {
            new Book("Мастер и Маргарита", "Булгаков", 1967, 480, "Роман"),
            new Magazine("National Geographic", "Редакция", 2024, 10, "Ежемесячно"),
            new DVD("Интерстеллар", "Нолан", 2014, 169, "Кристофер Нолан")
        };

        for (Item item : library) {
            System.out.println(item);
        }

        library[0].borrowItem();
        library[0].borrowItem();
        library[0].returnItem();
        System.out.println("\nПосле операций:");
        for (Item item : library) {
            System.out.println(item);
        }
    }
}