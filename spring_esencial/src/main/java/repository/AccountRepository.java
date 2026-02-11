package com.mendez.spring_esencial.repository;

import com.mendez.spring_esencial.domain.Producto;
import com.mendez.spring_esencial.domain.Proveedor;

import java.util.List;

public interface AccountRepository {
    String findAccountNumber(Integer userId);
}

public interface ProductoRepository {
    Producto guardarProducto(String nombre, Double precio);
}

public interface ProveedorRepository {
    Proveedor guardarProveedor(String nombre, List<Producto> productos);
}
