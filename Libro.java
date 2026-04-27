public class Libro {

    private int idLibro;
    private String titulo;
    private String autor;
    private String isbn;
    private double precio;
    private int stock;

    public Libro(int idLibro, String titulo, String autor, String isbn, double precio, int stock) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        setPrecio(precio);
        setStock(stock);
    }

    public int getIdLibro() {
        return idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.stock = stock;
    }

    public void descontarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }
        if (cantidad > this.stock) {
            throw new IllegalStateException("Stock insuficiente para el libro: " + titulo);
        }
        this.stock -= cantidad;
    }

    @Override
    public String toString() {
        return "Libro [ID: " + idLibro + ", Titulo: " + titulo
                + ", Autor: " + autor + ", ISBN: " + isbn
                + ", Precio: S/." + precio + ", Stock: " + stock + "]";
    }
}
