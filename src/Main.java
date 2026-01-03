public class Main {
    public static void main(String[] args) {
        Library myLibrary = new Library();

        myLibrary.addBook(new Book("101", "Design Patterns", "GoF"));
        myLibrary.addBook(new Book("102", "Effective Java", "Joshua Bloch"));
        myLibrary.addBook(new Book("103", "Clean Code", "Robert Martin"));
        myLibrary.addBook(new Book("104", "Java: A Beginner's Guide", "Herbert Schildt"));

        System.out.println("=== Full list of books ===");
        myLibrary.showAllBooks();

        System.out.println("\n=== Sorting books by title... ===");
        myLibrary.sortByTitle();
        myLibrary.showAllBooks();

        System.out.println("\n=== Searching for 'Clean Code' ===");
        Book found = myLibrary.findByTitle("Clean Code");
        System.out.println("Result: " + (found != null ? found : "Not found"));

        System.out.println("\n=== Books by Joshua Bloch ===");
        myLibrary.filterByAuthor("Joshua Bloch").forEach(System.out::println);

        System.out.println("\n=== Checking User Access Levels ===");
        LibraryUser standardUser = new LibraryUser("Alisher");
        LibraryUser premiumUser = new PremiumUser("Dina");

        standardUser.getAccessLevel();
        premiumUser.getAccessLevel();
    }
}