import java.time.Year;
import java.util.Objects;

public class Libro {
    private final String isbn;           // 13 dígitos
    private String titulo;
    private String autor;
    private int anio;                    // primitivo
    private Integer ejemplaresTotales;   // wrapper
    private Integer ejemplaresDisponibles; // wrapper
    private int vecesPrestado = 0;       // primitivo

    public Libro(String isbn, String titulo, String autor, int anio, int ejemplaresTotales) throws DatosInvalidosException {
        if (isbn == null || !isbn.matches("\\d{13}")) throw new DatosInvalidosException("ISBN debe tener 13 dígitos.");
        int currentYear = Year.now().getValue();
        if (anio < 1500 || anio > currentYear) throw new DatosInvalidosException("Año inválido.");
        if (ejemplaresTotales <= 0) throw new DatosInvalidosException("ejemplaresTotales debe ser > 0.");

        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.ejemplaresTotales = Integer.valueOf(ejemplaresTotales);
        this.ejemplaresDisponibles = Integer.valueOf(ejemplaresTotales);
    }

    public synchronized boolean estaDisponible() {
        return ejemplaresDisponibles > 0;
    }

    public synchronized void prestar() throws LibroNoDisponibleException {
        if (!estaDisponible()) throw new LibroNoDisponibleException("Libro no disponible: " + titulo);
        ejemplaresDisponibles = Integer.valueOf(ejemplaresDisponibles - 1);
        vecesPrestado++;
    }

    public synchronized void devolver() {
        if (ejemplaresDisponibles < ejemplaresTotales) {
            ejemplaresDisponibles = Integer.valueOf(ejemplaresDisponibles + 1);
        }
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnio() { return anio; }
    public Integer getEjemplaresTotales() { return ejemplaresTotales; }
    public Integer getEjemplaresDisponibles() { return ejemplaresDisponibles; }
    public int getVecesPrestado() { return vecesPrestado; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Libro)) return false;
        Libro libro = (Libro) o;
        return isbn.equals(libro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return String.format("%s | %s — %s (%d) — disponibles: %d/%d — prestado: %d",
                isbn, titulo, autor, anio, ejemplaresDisponibles, ejemplaresTotales, vecesPrestado);
    }
}
