import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> findBooks(Predicate<Book> filter) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (filter.test(book)) {
                result.add(book);
            }
        }
        return result;
    }

    public void showAllBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }
}