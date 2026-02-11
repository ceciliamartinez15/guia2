package implementation;

public class ProveedorRepositoryImpl implements ProveedorRepository {
    @Override
    public Proveedor guardarProveedor(final String nombre,
                                      final List<Producto> productos) {
        return new Proveedor(RandomGenerator.of("Random").nextInt(),
                nombre, productos);
    }
    }
