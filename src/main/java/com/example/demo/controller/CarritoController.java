package com.example.demo.controller;

 
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.model.ItemCarrito;
import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.service.CarritoService;

import java.util.List;

@RestController
@RequestMapping("/carrito")
public class CarritoController {

	@Autowired
    //private final CarritoService carritoService;
	 CarritoService carritoService;
	
	@Autowired
	//private final ProductoRepository productoRepository;
	ProductoRepository productoRepository;
	
    /*public CarritoController(CarritoService carritoService, ProductoRepository productoRepository) {
        this.carritoService = carritoService;
        this.productoRepository = productoRepository;
    }*/

    @PostMapping("/agregar/{id}/{cantidad}")
    public String agregarProducto(@PathVariable Long id, @PathVariable int cantidad) {
    	
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Producto no encontrado"
        	    ));
        carritoService.agregarProducto(producto, cantidad);
        return "Producto agregado";
    }

    @DeleteMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        carritoService.eliminarProducto(id);
        return "Producto eliminado";
    }

    @GetMapping("/total")
    public double total() {
        return carritoService.calcularTotal();
    }

    @GetMapping("/items")
    public List<ItemCarrito> items() {
        return carritoService.obtenerItems();
    }
}