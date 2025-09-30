import java.util.List;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("Пригоди Тома Сойєра", "Марк Твен", 1876));
        library.addBook(new Book("Майстер і Маргарита", "Михайло Булгаков", 1967));
        library.addBook(new Book("Кобзар", "Тарас Шевченко", 1840));
        library.addBook(new Book("Java. Complete Reference", "Герберт Шилдт", 2021));

        System.out.println("📚 Всі книги:");
        library.showAllBooks();

        System.out.println("\n📖 Книги автора Булгаков:");
        List<Book> bulgakovBooks = library.findBooks(b -> b.getAuthor().equals("Михайло Булгаков"));
        bulgakovBooks.forEach(System.out::println);

        System.out.println("\n📖 Книги після 1900 року:");
        List<Book> modernBooks = library.findBooks(b -> b.getYear() > 1900);
        modernBooks.forEach(System.out::println);

        System.out.println("\n📖 Книги з 'Java' у назві:");
        List<Book> javaBooks = library.findBooks(b -> b.getTitle().contains("Java"));
        javaBooks.forEach(System.out::println);
    }
}