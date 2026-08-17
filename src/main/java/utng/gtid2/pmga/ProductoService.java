package utng.gtid2.pmga;

import java.util.List;

public class ProductoService {

    private final ProductoDAO productoDAO;

    public ProductoService(ProductoDAO productoDAO) {
        this.productoDAO = productoDAO;
    }

    public List<Producto> listarProductos() {
        return productoDAO.listar();
    }

    public Producto buscarProducto(int id) {
        return productoDAO.buscarPorId(id);
    }

    public void registrarProducto(Producto producto) {
        productoDAO.insertar(producto);
    }

    public void actualizarProducto(Producto producto) {
        productoDAO.actualizar(producto);
    }

    public void eliminarProducto(int id) {
        productoDAO.eliminar(id);
    }
}