import java.util.ArrayList;
import java.util.List;

/**
 * Clase User: Modela un miembro de la biblioteca.
 */
public class User {
    private int userId;
    private String name;
    private List<Book> borrowedBooks;

    // Contador estático para IDs automáticas
    private static int nextUserId = 101;

    public User(String name) {
        this.userId = nextUserId++;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    // --- Getters ---
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public List<Book> getBorrowedBooks() { return borrowedBooks; }

    // --- Lógica de Préstamo ---
    public void addBook(Book book) {
        borrowedBooks.add(book);
    }

    public void removeBook(Book book) {
        borrowedBooks.remove(book);
    }

    // Método para mostrar los libros prestados por este usuario
    public void displayBorrowedBooks() {
        if (borrowedBooks.isEmpty()) {
            System.out.println("   (No tiene libros prestados actualmente)");
        } else {
            System.out.println("   --- Libros Prestados ---");
            for (Book book : borrowedBooks) {
                System.out.println("   - " + book.toString());
            }
        }
    }
}