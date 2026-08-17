package utng.gtid2.pmga;

import java.util.List;

/**
 * Define las operaciones CRUD para los productos.
 */
public interface ProductoDAO {

    /**
     * Obtiene todos los productos.
     *
     * @return lista de productos
     */
    List<Producto> listar();

    /**
     * Busca un producto por su identificador.
     *
     * @param id identificador del producto
     * @return producto encontrado o null si no existe
     */
    Producto buscarPorId(int id);

    /**
     * Inserta un nuevo producto.
     *
     * @param producto producto que se desea insertar
     */
    void insertar(Producto producto);

    /**
     * Actualiza un producto existente.
     *
     * @param producto producto con los datos actualizados
     */
    void actualizar(Producto producto);

    /**
     * Elimina un producto por su identificador.
     *
     * @param id identificador del producto que se desea eliminar
     */
    void eliminar(int id);
}