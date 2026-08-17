package utng.gtid2.pmga;

import java.util.List;

public interface ProductoDAO {

    List<Producto> listar();

    Producto buscarPorId(int id);

    void insertar(Producto producto);

    void actualizar(Producto producto);

    void eliminar(int id);
}