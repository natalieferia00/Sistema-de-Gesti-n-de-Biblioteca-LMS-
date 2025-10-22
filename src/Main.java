import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        boolean running = true;

        System.out.println("=========================================");
        System.out.println(" GESTIÓN AVANZADA DE BIBLIOTECA (LMS) ");
        System.out.println("=========================================");

        while (running) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Buscar Libro (Título/Autor/ISBN)");
            System.out.println("2. Ver Catálogo Completo");
            System.out.println("3. Prestar Libro (A Usuario)");
            System.out.println("4. Devolver Libro");
            System.out.println("5. Gestión de Administrador (Usuarios/Añadir)");
            System.out.println("6. Salir del Sistema");
            System.out.print("Elige una opción: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1:
                        handleSearch(scanner, library);
                        break;
                    case 2:
                        library.displayCatalogue();
                        break;
                    case 3:
                        handleBorrow(scanner, library);
                        break;
                    case 4:
                        handleReturn(scanner, library);
                        break;
                    case 5:
                        handleAdmin(scanner, library);
                        break;
                    case 6:
                        running = false;
                        System.out.println("\n Saliendo del sistema. ¡Gracias!");
                        break;
                    default:
                        System.out.println("Opción no válida. Inténtalo de nuevo.");
                }

            } catch (NumberFormatException e) {
                System.out.println(" Entrada inválida. Por favor, ingresa un número de opción.");
            }
        }
        scanner.close();
    }

    // --- Métodos de Interacción ---

    private static void handleSearch(Scanner scanner, Library library) {
        System.out.print("Introduce Título, Autor o ISBN para buscar: ");
        String query = scanner.nextLine().trim();
        List<Book> results = library.searchBooks(query);

        if (results.isEmpty()) {
            System.out.println(" No se encontraron libros que coincidan con la búsqueda.");
        } else {
            System.out.println("\n--- RESULTADOS DE BÚSQUEDA (" + results.size() + ") ---");
            for (Book book : results) {
                System.out.println(book.toString());
            }
            System.out.println("------------------------------------");
        }
    }

    private static void handleBorrow(Scanner scanner, Library library) {
        System.out.print("Introduce ISBN del libro: ");
        String isbn = scanner.nextLine().trim();

        System.out.print("Introduce ID de Usuario (ej. 101, 102): ");
        try {
            int userId = Integer.parseInt(scanner.nextLine().trim());
            library.borrowBook(isbn, userId);
        } catch (NumberFormatException e) {
            System.out.println("ID de Usuario inválida.");
        }
    }

    private static void handleReturn(Scanner scanner, Library library) {
        System.out.print("Introduce ISBN del libro a devolver: ");
        String isbn = scanner.nextLine().trim();

        System.out.print("Introduce ID de Usuario que devuelve el libro: ");
        try {
            int userId = Integer.parseInt(scanner.nextLine().trim());
            library.returnBook(isbn, userId);
        } catch (NumberFormatException e) {
            System.out.println("ID de Usuario inválida.");
        }
    }

    private static void handleAdmin(Scanner scanner, Library library) {
        System.out.println("\n--- MENÚ DE ADMINISTRADOR ---");
        System.out.println("1. Ver Miembros Registrados");
        System.out.println("2. Agregar Nuevo Libro");
        System.out.print("Elige una opción: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());

            switch(choice) {
                case 1:
                    library.displayAllUsers();
                    break;
                case 2:
                    handleAddBook(scanner, library);
                    break;
                default:
                    System.out.println(" Opción no válida.");
            }
        } catch (NumberFormatException e) {
            System.out.println(" Entrada inválida.");
        }
    }

    private static void handleAddBook(Scanner scanner, Library library) {
        System.out.println("\n--- AGREGAR NUEVO LIBRO ---");
        System.out.print("Título: ");
        String title = scanner.nextLine().trim();

        System.out.print("Autor: ");
        String author = scanner.nextLine().trim();

        System.out.print("ISBN: ");
        String isbn = scanner.nextLine().trim();

        if (title.isEmpty() || author.isEmpty() || isbn.isEmpty()) {
            System.out.println(" ERROR: Todos los campos deben ser completados.");
            return;
        }

        library.addBook(title, author, isbn);
    }
}