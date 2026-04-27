import java.time.LocalDate;

public class Venta {

    private int idVenta;
    private LocalDate fecha;
    private int cantidad;
    private double total;

    private Cliente cliente;
    private Libro libro;

    public Venta(int idVenta, LocalDate fecha, int cantidad, Cliente cliente, Libro libro) {
        if (fecha == null || cliente == null || libro == null) {
            throw new IllegalArgumentException("Fecha, cliente y libro son obligatorios.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }

        this.idVenta = idVenta;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.cliente = cliente;
        this.libro = libro;
        this.total = 0;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getTotal() {
        return total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Libro getLibro() {
        return libro;
    }

    public double calcularTotal() {
        return this.cantidad * this.libro.getPrecio();
    }

    public void registrarVenta() {
        this.libro.descontarStock(this.cantidad);
        this.total = calcularTotal();
    }

    @Override
    public String toString() {
        return "Venta [ID: " + idVenta
                + ", Fecha: " + fecha
                + ", Libro: " + libro.getTitulo()
                + ", Cliente: " + cliente.getNombre()
                + ", Cantidad: " + cantidad
                + ", Total: S/." + total + "]";
    }
}
