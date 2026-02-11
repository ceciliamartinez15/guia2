package implementation;

public class ProductoRepositoryImpl implements ProductoRepository{
@Override
    public Producto guardarProducto(final String nombre, final Double precio) {
        return new Producto(RandomGenerator.of("Random").nextInt(),nombre, precio);
    }
    }
