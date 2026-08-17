package utng.gtid2.pmga;

/**
 * Representa un producto de la tienda.
 * Contiene la información básica del producto,
 * como su identificador, nombre, precio y stock.
 */
public class Producto {

    private int id;
    private String nombre;
    private double precio;
    private int stock;

    /**
     * Constructor vacío de Producto.
     */
    public Producto() {
    }

    /**
     * Crea un producto con sus datos principales.
     *
     * @param id identificador del producto
     * @param nombre nombre del producto
     * @param precio precio del producto
     * @param stock cantidad disponible del producto
     */
    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    /**
     * Obtiene el identificador del producto.
     *
     * @return identificador del producto
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el identificador del producto.
     *
     * @param id nuevo identificador
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del producto.
     *
     * @return nombre del producto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del producto.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el precio del producto.
     *
     * @return precio del producto
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio del producto.
     *
     * @param precio nuevo precio
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Obtiene el stock disponible.
     *
     * @return cantidad disponible
     */
    public int getStock() {
        return stock;
    }

    /**
     * Establece el stock disponible.
     *
     * @param stock nueva cantidad disponible
     */
    public void setStock(int stock) {
        this.stock = stock;
    }
}