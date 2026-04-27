public class Cliente {

    private int idCliente;
    private String nombre;
    private String dni;
    private String correo;

    public Cliente(int idCliente, String nombre, String dni, String correo) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        setDni(dni);
        setCorreo(correo);
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public String getCorreo() {
        return correo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDni(String dni) {
        if (dni == null || dni.trim().isEmpty()) {
            throw new IllegalArgumentException("El DNI es obligatorio.");
        }
        this.dni = dni.trim();
    }

    public void setCorreo(String correo) {
        if (correo == null || !correo.contains("@")) {
            throw new IllegalArgumentException("Correo invalido.");
        }
        this.correo = correo.trim();
    }

    @Override
    public String toString() {
        return "Cliente [ID: " + idCliente + ", Nombre: " + nombre
                + ", DNI: " + dni + ", Correo: " + correo + "]";
    }
}
