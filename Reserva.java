import java.time.LocalDate;

public class Reserva {

    public enum EstadoReserva {
        PENDIENTE,
        CANCELADA,
        ATENDIDA
    }

    private int idReserva;
    private LocalDate fechaReserva;
    private EstadoReserva estado;

    private Cliente cliente;
    private Libro libro;

    public Reserva(int idReserva, LocalDate fechaReserva, Cliente cliente, Libro libro) {
        if (fechaReserva == null || cliente == null || libro == null) {
            throw new IllegalArgumentException("Fecha, cliente y libro son obligatorios.");
        }

        this.idReserva = idReserva;
        this.fechaReserva = fechaReserva;
        this.cliente = cliente;
        this.libro = libro;
        this.estado = EstadoReserva.PENDIENTE;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public EstadoReserva getEstado() {
        return estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setEstado(EstadoReserva estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo.");
        }
        this.estado = estado;
    }

    public void registrarReserva() {
        this.estado = EstadoReserva.PENDIENTE;
    }

    public void cancelarReserva() {
        this.estado = EstadoReserva.CANCELADA;
    }

    @Override
    public String toString() {
        return "Reserva [ID: " + idReserva
                + ", Fecha: " + fechaReserva
                + ", Libro: " + libro.getTitulo()
                + ", Cliente: " + cliente.getNombre()
                + ", Estado: " + estado + "]";
    }
}
