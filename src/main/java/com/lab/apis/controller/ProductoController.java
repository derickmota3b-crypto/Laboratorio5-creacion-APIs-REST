package com.lab.apis.controller;

import com.lab.apis.model.Producto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final List<Producto> productos = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public ProductoController() {
        inicializarDatos();
    }

    private void inicializarDatos() {
        productos.add(new Producto(idCounter.incrementAndGet(), "Laptop HP Pavilion 15", 899.99, "Electrónica"));
        productos.add(new Producto(idCounter.incrementAndGet(), "Mouse Logitech MX Master 3", 99.99, "Accesorios"));
        productos.add(new Producto(idCounter.incrementAndGet(), "Monitor Samsung 27\" Curvo", 349.99, "Monitores"));
        productos.add(new Producto(idCounter.incrementAndGet(), "Teclado Mecánico Keychron K2", 89.99, "Accesorios"));
        productos.add(new Producto(idCounter.incrementAndGet(), "Disco SSD Samsung 1TB", 129.99, "Almacenamiento"));
    }

    @GetMapping
    public ResponseEntity<List<Producto>> obtenerTodos() {
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        Optional<Producto> producto = productos.stream().filter(p -> p.getId().equals(id)).findFirst();
        return producto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto producto) {
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        producto.setId(idCounter.incrementAndGet());
        productos.add(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(producto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarCompleto(@PathVariable Long id, @RequestBody Producto productoActualizado) {
        Optional<Producto> productoOpt = productos.stream().filter(p -> p.getId().equals(id)).findFirst();
        if (productoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Producto producto = productoOpt.get();
        producto.setNombre(productoActualizado.getNombre());
        producto.setPrecio(productoActualizado.getPrecio());
        producto.setCategoria(productoActualizado.getCategoria());
        return ResponseEntity.ok(producto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Producto> actualizarParcial(@PathVariable Long id, @RequestBody Producto productoParcial) {
        Optional<Producto> productoOpt = productos.stream().filter(p -> p.getId().equals(id)).findFirst();
        if (productoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Producto producto = productoOpt.get();
        if (productoParcial.getNombre() != null) {
            producto.setNombre(productoParcial.getNombre());
        }
        if (productoParcial.getPrecio() != null) {
            producto.setPrecio(productoParcial.getPrecio());
        }
        if (productoParcial.getCategoria() != null) {
            producto.setCategoria(productoParcial.getCategoria());
        }
        return ResponseEntity.ok(producto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean removed = productos.removeIf(p -> p.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}