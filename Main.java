import java.time.LocalDate;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("************ SISTEMA PAGETURNER ************\n");

        Libro libro1 = new Libro(1, "Introduccion a Java", "Deitel", "978-0-13-468599-1", 85.00, 3);
        Libro libro2 = new Libro(2, "Estructuras de Datos", "Cormen", "978-0-26-204630-5", 120.00, 0);

        Cliente cliente1 = new Cliente(1, "Luis Torres", "74123456", "ltorres@correo.com");
        Cliente cliente2 = new Cliente(2, "Ana Flores", "76543210", "aflores@correo.com");

        System.out.println("--- Libros registrados ---");
        System.out.println(libro1);
        System.out.println(libro2);

        System.out.println("\n--- Clientes registrados ---");
        System.out.println(cliente1);
        System.out.println(cliente2);

        ArrayList<Venta> ventas = new ArrayList<>();
        ArrayList<Reserva> reservas = new ArrayList<>();

        System.out.println("\n--- Registrar venta ---");
        try {
            Venta venta1 = new Venta(1, LocalDate.now(), 2, cliente1, libro1);
            venta1.registrarVenta();
            ventas.add(venta1);
            System.out.println(venta1);
            System.out.println("Stock restante de '" + libro1.getTitulo() + "': " + libro1.getStock());
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("No se pudo registrar venta: " + e.getMessage());
        }

        System.out.println("\n--- Registrar reserva ---");
        if (libro2.getStock() == 0) {
            Reserva reserva1 = new Reserva(1, LocalDate.now(), cliente2, libro2);
            reserva1.registrarReserva();
            reservas.add(reserva1);
            System.out.println(reserva1);
        } else {
            System.out.println("El libro tiene stock, proceda a comprar directamente.");
        }

        System.out.println("\n--- Otra venta para reporte ---");
        try {
            Venta venta2 = new Venta(2, LocalDate.now(), 1, cliente2, libro1);
            venta2.registrarVenta();
            ventas.add(venta2);
            System.out.println(venta2);
            System.out.println("Stock restante de '" + libro1.getTitulo() + "': " + libro1.getStock());
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("No se pudo registrar venta: " + e.getMessage());
        }

        int ventasLibro1 = 0;
        int ventasLibro2 = 0;
        int unidadesLibro1 = 0;
        int unidadesLibro2 = 0;
        double ingresosLibro1 = 0;
        double ingresosLibro2 = 0;

        for (Venta v : ventas) {
            if (v.getLibro().getIdLibro() == libro1.getIdLibro()) {
                ventasLibro1++;
                unidadesLibro1 += v.getCantidad();
                ingresosLibro1 += v.getTotal();
            } else if (v.getLibro().getIdLibro() == libro2.getIdLibro()) {
                ventasLibro2++;
                unidadesLibro2 += v.getCantidad();
                ingresosLibro2 += v.getTotal();
            }
        }

        int reservasPendientesLibro2 = 0;
        for (Reserva r : reservas) {
            if (r.getLibro().getIdLibro() == libro2.getIdLibro()
                    && r.getEstado() == Reserva.EstadoReserva.PENDIENTE) {
                reservasPendientesLibro2++;
            }
        }

        System.out.println("\n--- Reporte por libro ---");
        System.out.println(libro1.getTitulo() + " -> Ventas: " + ventasLibro1
                + ", Unidades: " + unidadesLibro1 + ", Ingresos: S/." + ingresosLibro1);
        System.out.println(libro2.getTitulo() + " -> Ventas: " + ventasLibro2
                + ", Unidades: " + unidadesLibro2 + ", Ingresos: S/." + ingresosLibro2);
        System.out.println("Reservas pendientes de '" + libro2.getTitulo() + "': " + reservasPendientesLibro2);
    }
}
