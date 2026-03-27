package com.example.demo.service;

 
import org.springframework.stereotype.Service;

import com.example.demo.model.ItemCarrito;
import com.example.demo.model.Producto;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarritoService {

    private final List<ItemCarrito> items = new ArrayList<>();

    public void agregarProducto(Producto producto, int cantidad) {
        items.stream()
             .filter(i -> i.getProducto().getId().equals(producto.getId()))
             .findFirst()
             .ifPresentOrElse(
                 i -> i.setCantidad(i.getCantidad() + cantidad),
                 () -> items.add(new ItemCarrito(producto, cantidad))
             );
    }

    public void eliminarProducto(Long productoId) {
        items.removeIf(i -> i.getProducto().getId().equals(productoId));
    }

    public double calcularTotal() {
        return items.stream()
                    .mapToDouble(ItemCarrito::getSubtotal)
                    .sum();
    }

    public List<ItemCarrito> obtenerItems() {
        return items;
    }
}
