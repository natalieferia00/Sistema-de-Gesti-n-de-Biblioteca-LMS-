import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase Library: Gestiona colecciones de libros y usuarios.
 */
public class Library {
    private List<Book> catalogue;
    private List<User> members;
    private final double FINE_PER_DAY = 0.50; // $0.50 por día de retraso

    public Library() {
        this.catalogue = new ArrayList<>();
        this.members = new ArrayList<>();

        // Inicializar datos
        catalogue.add(new Book("Cien Años de Soledad", "Gabo", "978-0307474728"));
        catalogue.add(new Book("El Señor de los Anillos", "J.R.R. Tolkien", "978-0618260214"));
        catalogue.add(new Book("1984", "George Orwell", "978-0451524935"));

        members.add(new User("Alice Johnson"));
        members.add(new User("Bob Smith"));
    }

    // --- Gestión de Usuarios ---

    public User findUserById(int userId) {
        for (User user : members) {
            if (user.getUserId() == userId) {
                return user;
            }
        }
        return null;
    }

    public void displayAllUsers() {
        if (members.isEmpty()) {
            System.out.println("No hay miembros registrados.");
            return;
        }
        System.out.println("\n--- MIEMBROS REGISTRADOS ---");
        for (User user : members) {
            System.out.printf("ID: %d | Nombre: %s\n", user.getUserId(), user.getName());
            user.displayBorrowedBooks();
        }
        System.out.println("---------------------------");
    }

    // --- Búsqueda Avanzada de Libros ---

    public List<Book> searchBooks(String query) {
        String lowerQuery = query.toLowerCase();

        // Usamos Streams para una búsqueda más concisa
        return catalogue.stream()
                .filter(book ->
                        book.getTitle().toLowerCase().contains(lowerQuery) ||
                                book.getAuthor().toLowerCase().contains(lowerQuery) ||
                                book.getIsbn().equals(lowerQuery)
                )
                .collect(Collectors.toList());
    }

    // --- Lógica de Préstamo y Devolución ---

    public boolean borrowBook(String isbn, int userId) {
        Book book = searchBooks(isbn).stream().filter(b -> b.getIsbn().equals(isbn)).findFirst().orElse(null);
        User user = findUserById(userId);

        if (book == null) {
            System.out.println(" ERROR: Libro con ISBN " + isbn + " no encontrado.");
            return false;
        }
        if (user == null) {
            System.out.println(" ERROR: Usuario con ID " + userId + " no encontrado.");
            return false;
        }
        if (book.isBorrowed()) {
            System.out.println(" ERROR: El libro '" + book.getTitle() + "' ya está prestado.");
            return false;
        }
        if (user.getBorrowedBooks().size() >= 3) {
            System.out.println(" ERROR: El usuario ha alcanzado el límite de 3 libros prestados.");
            return false;
        }


        book.borrow(); // Establece la fecha de devolución
        user.addBook(book);
        System.out.println("PRÉSTAMO EXITOSO: '" + book.getTitle() + "' a " + user.getName() +
                ". Debe ser devuelto antes de " + book.getDueDate());
        return true;
    }

    public boolean returnBook(String isbn, int userId) {
        Book book = searchBooks(isbn).stream().filter(b -> b.getIsbn().equals(isbn)).findFirst().orElse(null);
        User user = findUserById(userId);

        if (book == null || user == null) {
            System.out.println("ERROR: Libro o Usuario no encontrado.");
            return false;
        }
        if (!book.isBorrowed() || !user.getBorrowedBooks().contains(book)) {
            System.out.println("ERROR: Este libro no figura como prestado a este usuario.");
            return false;
        }

        // 1. Calcular Multa
        double fine = calculateFine(book);

        // 2. Procesar Devolución
        book.returnBook();
        user.removeBook(book);
        System.out.println("DEVOLUCIÓN EXITOSA: El libro '" + book.getTitle() + "' ha sido devuelto.");

        // 3. Imprimir Multa
        if (fine > 0) {
            System.out.printf(" AVISO: El libro tenía %.0f días de retraso. Multa a pagar: $%.2f\n",
                    (fine / FINE_PER_DAY), fine);
        } else {
            System.out.println("Devolución a tiempo. No hay multas.");
        }

        return true;
    }

    // --- Lógica de Multas ---

    public double calculateFine(Book book) {
        if (book.getDueDate() == null || book.getDueDate().isAfter(LocalDate.now())) {
            return 0.0; // A tiempo
        }

        long daysLate = ChronoUnit.DAYS.between(book.getDueDate(), LocalDate.now());
        if (daysLate <= 0) return 0.0;

        return daysLate * FINE_PER_DAY;
    }

    // (Otros métodos como addBook, displayCatalogue, etc., permanecen iguales o se simplifican)

    public void addBook(String title, String author, String isbn) {
        catalogue.add(new Book(title, author, isbn));
        System.out.println("AGREGADO: '" + title + "' ha sido añadido al catálogo.");
    }

    public void displayCatalogue() {
        if (catalogue.isEmpty()) {
            System.out.println("El catálogo está vacío.");
            return;
        }
        System.out.println("\n--- CATÁLOGO DE LIBROS ---");
        for (Book book : catalogue) {
            System.out.println(book.toString());
        }
        System.out.println("--------------------------");
    }
}