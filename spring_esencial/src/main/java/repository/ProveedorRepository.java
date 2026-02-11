package repository;

public interface ProveedorRepository {
    Proveedor guardarProveedor(final String nombre, final List<Producto> productos);

}
