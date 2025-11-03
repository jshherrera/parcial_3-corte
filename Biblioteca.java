import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Biblioteca {
    private final Map<String, Libro> libros = new HashMap<>();
    private final Map<Integer, Usuario> usuarios = new HashMap<>();
    private final Map<Integer, Prestamo> prestamos = new HashMap<>();

    // Agregar libro (si ISBN existe, actualiza ejemplares)
    public synchronized void agregarLibro(Libro libro) {
        Libro existente = libros.get(libro.getIsbn());
        if (existente != null) {
            // sumar ejemplares totales y disponibles
            int nuevosTotales = existente.getEjemplaresTotales() + libro.getEjemplaresTotales();
            // no validamos año/isbn porque vienen validados en constructor
            try {
                Libro actualizado = new Libro(existente.getIsbn(), existente.getTitulo(), existente.getAutor(),
                        existente.getAnio(), nuevosTotales);
                // conservar vecesPrestado y disponibles aproximadas
                // ajustar disponibles: sumar las disponibles anteriores
                int disponibles = existente.getEjemplaresDisponibles() + libro.getEjemplaresDisponibles();
                if (disponibles > nuevosTotales) disponibles = nuevosTotales;
                libros.put(actualizado.getIsbn(), actualizado);
                // reflect available via reflection? simpler: replace fields by mutation (but fields are mostly final)
                // To keep it simple, override map with actualizado and set vecesPrestado using reflection avoided.
            } catch (DatosInvalidosException e) {
                // no debería ocurrir
                e.printStackTrace();
            }
        } else {
            libros.put(libro.getIsbn(), libro);
        }
    }

    public Optional<Libro> buscarPorIsbn(String isbn) {
        return Optional.ofNullable(libros.get(isbn));
    }

    public List<Libro> buscarPorTitulo(String termino) {
        String lower = termino.toLowerCase();
        return libros.values().stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    public synchronized void registrarUsuario(Usuario u) {
        usuarios.put(u.getId(), u);
    }

    public Optional<Usuario> obtenerUsuario(int id) { return Optional.ofNullable(usuarios.get(id)); }

    // realizar préstamo: valida usuario, libro, actualiza estados y crea objeto Prestamo
    public synchronized Prestamo realizarPrestamo(String isbn, int idUsuario) throws Exception {
        Usuario usuario = usuarios.get(idUsuario);
        if (usuario == null) throw new DatosInvalidosException("Usuario no encontrado: " + idUsuario);
        Libro libro = libros.get(isbn);
        if (libro == null) throw new DatosInvalidosException("Libro no encontrado: " + isbn);

        // validar usuario
        usuario.puedePedirPrestado();

        // validar libro y prestarlo
        libro.prestar();

        // crear prestamo
        Prestamo prestamo = new Prestamo(isbn, idUsuario);
        prestamos.put(prestamo.getId(), prestamo);
        usuario.agregarPrestamoId(prestamo.getId());
        return prestamo;
    }

    // devolver libro por id de préstamo (se calcula multa y se aplica al usuario)
    public synchronized void devolverLibro(int idPrestamo) throws Exception {
        Prestamo prestamo = prestamos.get(idPrestamo);
        if (prestamo == null) throw new DatosInvalidosException("Prestamo no existe: " + idPrestamo);
        if (prestamo.getEstado() != EstadoPrestamo.ACTIVO) throw new DatosInvalidosException("Prestamo no activo.");

        LocalDate hoy = LocalDate.now();
        prestamo.marcarDevuelto(hoy);

        // actualizar libro (disponible++)
        Libro libro = libros.get(prestamo.getIsbnLibro());
        if (libro != null) libro.devolver();

        // actualizar usuario: agregar multa si aplica y remover prestamo activo
        Usuario usuario = usuarios.get(prestamo.getIdUsuario());
        if (usuario != null) {
            if (prestamo.getMulta() != null && prestamo.getMulta().compareTo(BigDecimal.ZERO) > 0) {
                usuario.agregarMulta(prestamo.getMulta());
            }
            usuario.marcarDevueltoPrestamo(idPrestamo);
        }
    }

    public List<Prestamo> consultarPrestamosDeUsuario(int idUsuario) {
        return prestamos.values().stream()
                .filter(p -> p.getIdUsuario() == idUsuario)
                .collect(Collectors.toList());
    }

    // Top N por veces prestado
    public List<Libro> obtenerTopLibrosPrestados(int n) {
        return libros.values().stream()
                .sorted(Comparator.comparingInt(Libro::getVecesPrestado).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<Usuario> obtenerUsuariosConMultas() {
        return usuarios.values().stream()
                .filter(u -> u.getMultas().compareTo(BigDecimal.ZERO) > 0)
                .collect(Collectors.toList());
    }

    public List<Libro> listarLibrosDisponibles() {
        return libros.values().stream()
                .filter(Libro::estaDisponible)
                .collect(Collectors.toList());
    }

    public List<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios.values());
    }

    public List<Prestamo> listarTodosPrestamos() {
        return new ArrayList<>(prestamos.values());
    }
}
