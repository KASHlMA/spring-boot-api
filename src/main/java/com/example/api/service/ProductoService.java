package com.example.api.service;

import com.example.api.model.Producto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    private final List<Producto> productos = new ArrayList<>();

    public ProductoService() {
        productos.add(new Producto(1L, "Laptop", 15999.99));
        productos.add(new Producto(2L, "Mouse", 299.50));
        productos.add(new Producto(3L, "Teclado", 450.00));
        productos.add(new Producto(4L, "Monitor", 5999.99));
        productos.add(new Producto(5L, "Audifonos", 899.00));
    }

    public List<Producto> obtenerTodos() {
        return productos;
    }

    public Producto obtenerPorId(Long id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}
