import java.util.*;
import java.util.stream.Collectors;

public class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public Book findByTitle(String title) {
        return books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

    public List<Book> filterByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public void sortByTitle() {
        books.sort(Comparator.comparing(Book::getTitle));
    }

    public void showAllBooks() {
        books.forEach(System.out::println);
    }

    public static void main(String[] args) {
        Library myLibrary = new Library();

        myLibrary.addBook(new Book("1", "Java Programming", "Deitel"));
        myLibrary.addBook(new Book("2", "Clean Code", "Robert Martin"));
        myLibrary.addBook(new Book("3", "Effective Java", "Joshua Bloch"));

        System.out.println("--- All Books ---");
        myLibrary.showAllBooks();

        System.out.println("\n--- Sorting by Title ---");
        myLibrary.sortByTitle();
        myLibrary.showAllBooks();

        System.out.println("\n--- Search: Clean Code ---");
        System.out.println(myLibrary.findByTitle("Clean Code"));

        System.out.println("\n--- Polymorphism Example ---");
        LibraryUser user1 = new LibraryUser("Ivan");
        LibraryUser user2 = new PremiumUser("Elena");

        user1.getAccessLevel();
        user2.getAccessLevel();
    }
}