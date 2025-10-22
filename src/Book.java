import java.time.LocalDate;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isBorrowed;
    private LocalDate dueDate; // Fecha límite de devolución (simulada)

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isBorrowed = false;
    }

    // --- Getters ---
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public boolean isBorrowed() { return isBorrowed; }
    public LocalDate getDueDate() { return dueDate; }

    // --- Métodos de Estado ---

    // Al prestar, establecemos la fecha de devolución (ej. 14 días)
    public void borrow() {
        this.isBorrowed = true;
        this.dueDate = LocalDate.now().plusDays(14);
    }

    // Al devolver, limpiamos la fecha
    public void returnBook() {
        this.isBorrowed = false;
        this.dueDate = null;
    }

    @Override
    public String toString() {
        String status = isBorrowed ?
                String.format("PRESTADO  (Devolución: %s)", dueDate) :
                "DISPONIBLE ";
        return String.format("Título: %s | Autor: %s | ISBN: %s | Estado: %s", title, author, isbn, status);
    }
}