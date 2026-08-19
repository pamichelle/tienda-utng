package utng.gtid2.pmga;

/**
 * Representa un producto de la tienda.
 */
public class Producto {

    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private boolean activo;

    /**
     * Constructor vacío de Producto.
     */
    public Producto() {
        this.activo = true;
    }

    /**
     * Crea un producto con sus datos principales.
     *
     * @param id identificador del producto
     * @param nombre nombre del producto
     * @param precio precio del producto
     * @param stock cantidad disponible
     */
    public Producto(int id, String nombre, double precio, int stock) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre del producto no puede ser nulo");
        }

        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.activo = true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}