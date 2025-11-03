import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

public class Usuario {
    private static final AtomicInteger SEQ = new AtomicInteger(1);
    private final int id;                  // primitivo autogenerado
    private String nombre;
    private String email;
    private final List<Integer> prestamosIds = new ArrayList<>(); // IDs de préstamos
    private BigDecimal multas = BigDecimal.ZERO; // BigDecimal para dinero
    private Integer maxPrestamos = Integer.valueOf(3); // wrapper

    private static final BigDecimal MULTA_TOPE = BigDecimal.valueOf(5000);

    public Usuario(String nombre, String email) throws DatosInvalidosException {
        if (nombre == null || nombre.isBlank()) throw new DatosInvalidosException("Nombre inválido.");
        if (email == null || !validarEmail(email)) throw new DatosInvalidosException("Email inválido.");
        this.id = SEQ.getAndIncrement();
        this.nombre = nombre;
        this.email = email;
    }

    private boolean validarEmail(String email) {
        Pattern p = Pattern.compile("^[\\w-.]+@[\\w-]+\\.[a-zA-Z]{2,}$");
        return p.matcher(email).matches();
    }

    public boolean puedePedirPrestado() throws UsuarioSinCupoException {
        if (prestamosIds.size() >= maxPrestamos) throw new UsuarioSinCupoException("Usuario ya tiene el máximo de préstamos.");
        if (multas.compareTo(MULTA_TOPE) > 0) throw new UsuarioSinCupoException("Usuario supera el tope de multas.");
        return true;
    }

    public void agregarPrestamoId(int idPrestamo) { prestamosIds.add(idPrestamo); }

    public void marcarDevueltoPrestamo(int idPrestamo) { prestamosIds.remove(Integer.valueOf(idPrestamo)); }

    public void agregarMulta(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) return;
        multas = multas.add(valor);
        if (multas.compareTo(MULTA_TOPE) > 0) {
            multas = MULTA_TOPE; // respetar regla multa ≤ $5000
        }
    }

    public BigDecimal getMultas() { return multas; }

    public void pagarMultas(BigDecimal pago) throws DatosInvalidosException {
        if (pago == null || pago.compareTo(BigDecimal.ZERO) <= 0) throw new DatosInvalidosException("Pago inválido.");
        multas = multas.subtract(pago);
        if (multas.compareTo(BigDecimal.ZERO) < 0) multas = BigDecimal.ZERO;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public List<Integer> getPrestamosIds() { return prestamosIds; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario)) return false;
        Usuario usuario = (Usuario) o;
        return id == usuario.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("ID:%d | %s — %s — prestamos=%d — multas=%s", id, nombre, email, prestamosIds.size(), multas);
    }
}
