import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class BibliotecaApp {
    private static final Biblioteca biblioteca = new Biblioteca();
    private static final Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter DF = DateTimeFormatter.ISO_LOCAL_DATE;

    public static void main(String[] args) {
        cargarDatosEjemplo();

        boolean running = true;
        while (running) {
            mostrarMenu();
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1": opcionAgregarLibro(); break;
                case "2": opcionRegistrarUsuario(); break;
                case "3": opcionRealizarPrestamo(); break;
                case "4": opcionDevolverLibro(); break;
                case "5": opcionConsultarLibrosDisponibles(); break;
                case "6": opcionConsultarPrestamosUsuario(); break;
                case "7": opcionListarUsuariosConMultas(); break;
                case "8": opcionTop5Libros(); break;
                case "9": running = false; break;
                default: System.out.println("Opción inválida."); break;
            }
        }
        System.out.println("Saliendo... ¡hasta luego!");
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n--- Biblioteca ---");
        System.out.println("1. Agregar libro");
        System.out.println("2. Registrar usuario");
        System.out.println("3. Realizar préstamo");
        System.out.println("4. Devolver libro");
        System.out.println("5. Consultar libros disponibles");
        System.out.println("6. Consultar préstamos de usuario");
        System.out.println("7. Listar usuarios con multas");
        System.out.println("8. Top 5 libros más prestados");
        System.out.println("9. Salir");
        System.out.print("Opción: ");
    }

    private static void opcionAgregarLibro() {
        try {
            System.out.print("ISBN (13 dígitos): ");
            String isbn = sc.nextLine().trim();
            System.out.print("Título: ");
            String titulo = sc.nextLine().trim();
            System.out.print("Autor: ");
            String autor = sc.nextLine().trim();
            System.out.print("Año: ");
            int anio = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Ejemplares totales: ");
            int ejemplares = Integer.parseInt(sc.nextLine().trim());

            Libro libro = new Libro(isbn, titulo, autor, anio, ejemplares);
            biblioteca.agregarLibro(libro);
            System.out.println("Libro agregado: " + libro);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void opcionRegistrarUsuario() {
        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine().trim();
            System.out.print("Email: ");
            String email = sc.nextLine().trim();

            Usuario u = new Usuario(nombre, email);
            biblioteca.registrarUsuario(u);
            System.out.println("Usuario registrado: " + u);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void opcionRealizarPrestamo() {
        try {
            System.out.print("ISBN del libro: ");
            String isbn = sc.nextLine().trim();
            System.out.print("ID de usuario: ");
            int idu = Integer.parseInt(sc.nextLine().trim());

            Prestamo p = biblioteca.realizarPrestamo(isbn, idu);
            System.out.println("Préstamo realizado: " + p);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void opcionDevolverLibro() {
        try {
            System.out.print("ID de préstamo: ");
            int idp = Integer.parseInt(sc.nextLine().trim());
            biblioteca.devolverLibro(idp);
            System.out.println("Devolución procesada para préstamo: " + idp);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void opcionConsultarLibrosDisponibles() {
        List<Libro> list = biblioteca.listarLibrosDisponibles();
        if (list.isEmpty()) System.out.println("No hay libros disponibles.");
        else list.forEach(System.out::println);
    }

    private static void opcionConsultarPrestamosUsuario() {
        try {
            System.out.print("ID de usuario: ");
            int idu = Integer.parseInt(sc.nextLine().trim());
            List<Prestamo> prestamos = biblioteca.consultarPrestamosDeUsuario(idu);
            if (prestamos.isEmpty()) System.out.println("Usuario no tiene préstamos registrados.");
            else prestamos.forEach(System.out::println);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void opcionListarUsuariosConMultas() {
        List<Usuario> conMultas = biblioteca.obtenerUsuariosConMultas();
        if (conMultas.isEmpty()) System.out.println("No hay usuarios con multas.");
        else conMultas.forEach(System.out::println);
    }

    private static void opcionTop5Libros() {
        List<Libro> top = biblioteca.obtenerTopLibrosPrestados(5);
        if (top.isEmpty()) System.out.println("No hay registros de préstamos aún.");
        else {
            System.out.println("Top libros:");
            top.forEach(System.out::println);
        }
    }

    private static void cargarDatosEjemplo() {
        try {
            biblioteca.agregarLibro(new Libro("9781234567890", "Estructuras de Datos", "A. Autor", 2015, 3));
            biblioteca.agregarLibro(new Libro("9781234567891", "Programación en Java", "B. Autor", 2018, 2));
            biblioteca.agregarLibro(new Libro("9781234567892", "Algoritmos", "C. Autor", 2010, 1));

            Usuario u1 = new Usuario("María Pérez", "maria@example.com");
            Usuario u2 = new Usuario("Juan Gómez", "juan@example.com");
            biblioteca.registrarUsuario(u1);
            biblioteca.registrarUsuario(u2);
        } catch (Exception e) {
            System.err.println("Error cargando datos de ejemplo: " + e.getMessage());
        }
    }
}
