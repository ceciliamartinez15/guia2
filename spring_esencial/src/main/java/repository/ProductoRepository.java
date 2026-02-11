package repository;

public interface ProductoRepository {
    Producto guardarProducto(final String nombre, final Double precio);
}
