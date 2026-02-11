package com.mendez.spring_esencial.domain;

import java.util.List;

public class Producto {
    private Integer id;
    private String nombre;
    private Double precio;

    public Producto(Integer id, String nombre, Double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
}

public class Proveedor {
    private Integer id;
    private String nombre;
    private List<Producto> productosOfrecidos;

    public Proveedor(Integer id, String nombre, List<Producto> productosOfrecidos) {
        this.id = id;
        this.nombre = nombre;
        this.productosOfrecidos = productosOfrecidos;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public List<Producto> getProductosOfrecidos() { return productosOfrecidos; }
    public void setProductosOfrecidos(List<Producto> productosOfrecidos) {
        this.productosOfrecidos = productosOfrecidos;
    }
}
