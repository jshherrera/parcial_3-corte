import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class Prestamo {
    private static final AtomicInteger SEQ = new AtomicInteger(1);
    private final int id;
    private final String isbnLibro;
    private final int idUsuario;
    private final LocalDate fechaPrestamo;
    private final LocalDate fechaDevolucionEsperada;
    private LocalDate fechaDevolucionReal;
    private EstadoPrestamo estado;
    private BigDecimal multa = BigDecimal.ZERO;

    private static final BigDecimal MULTA_POR_DIA = BigDecimal.valueOf(500L);

    public Prestamo(String isbnLibro, int idUsuario) {
        this.id = SEQ.getAndIncrement();
        this.isbnLibro = isbnLibro;
        this.idUsuario = idUsuario;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucionEsperada = fechaPrestamo.plusDays(14);
        this.estado = EstadoPrestamo.ACTIVO;
    }

    public int getId() { return id; }
    public String getIsbnLibro() { return isbnLibro; }
    public int getIdUsuario() { return idUsuario; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucionEsperada() { return fechaDevolucionEsperada; }
    public LocalDate getFechaDevolucionReal() { return fechaDevolucionReal; }
    public EstadoPrestamo getEstado() { return estado; }
    public BigDecimal getMulta() { return multa; }

    public void marcarDevuelto(LocalDate fechaDevolucion) {
        if (estado != EstadoPrestamo.ACTIVO) return;
        this.fechaDevolucionReal = fechaDevolucion;
        long diasRetraso = 0;
        if (fechaDevolucion.isAfter(fechaDevolucionEsperada)) {
            diasRetraso = ChronoUnit.DAYS.between(fechaDevolucionEsperada, fechaDevolucion);
            multa = MULTA_POR_DIA.multiply(BigDecimal.valueOf(diasRetraso));
            estado = EstadoPrestamo.VENCIDO;
        } else {
            estado = EstadoPrestamo.DEVUELTO;
            multa = BigDecimal.ZERO;
        }
    }

    public void verificarVencimiento() {
        if (estado == EstadoPrestamo.ACTIVO && LocalDate.now().isAfter(fechaDevolucionEsperada)) {
            long dias = ChronoUnit.DAYS.between(fechaDevolucionEsperada, LocalDate.now());
            multa = MULTA_POR_DIA.multiply(BigDecimal.valueOf(dias));
            estado = EstadoPrestamo.VENCIDO;
        }
    }

    @Override
    public String toString() {
        return String.format("Prestamo[%d] libro=%s usuario=%d prest=%s due=%s estado=%s multa=%s",
                id, isbnLibro, idUsuario, fechaPrestamo, fechaDevolucionEsperada, estado, multa);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Prestamo)) return false;
        Prestamo prestamo = (Prestamo) o;
        return id == prestamo.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
