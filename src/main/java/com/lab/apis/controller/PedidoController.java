package com.lab.apis.controller;

import com.lab.apis.model.Pedido;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final List<Pedido> pedidos = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public PedidoController() {
        inicializarDatos();
    }

    private void inicializarDatos() {
        pedidos.add(new Pedido(idCounter.incrementAndGet(), "Andrea Morales", "Laptop HP Pavilion 15", 1, 899.99, "PENDIENTE"));
        pedidos.add(new Pedido(idCounter.incrementAndGet(), "José Ramírez", "Mouse Logitech MX Master 3", 2, 199.98, "ENVIADO"));
        pedidos.add(new Pedido(idCounter.incrementAndGet(), "Carmen Vásquez", "Monitor Samsung 27\" Curvo", 1, 349.99, "ENTREGADO"));
        pedidos.add(new Pedido(idCounter.incrementAndGet(), "Diego Castillo", "Teclado Mecánico Keychron K2", 3, 269.97, "PENDIENTE"));
        pedidos.add(new Pedido(idCounter.incrementAndGet(), "Elena Herrera", "Disco SSD Samsung 1TB", 2, 259.98, "CANCELADO"));
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> obtenerTodos() {
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtenerPorId(@PathVariable Long id) {
        Optional<Pedido> pedido = pedidos.stream().filter(p -> p.getId().equals(id)).findFirst();
        return pedido.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pedido> crear(@RequestBody Pedido pedido) {
        if (pedido.getCliente() == null || pedido.getCliente().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        pedido.setId(idCounter.incrementAndGet());
        pedidos.add(pedido);
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizarCompleto(@PathVariable Long id, @RequestBody Pedido pedidoActualizado) {
        Optional<Pedido> pedidoOpt = pedidos.stream().filter(p -> p.getId().equals(id)).findFirst();
        if (pedidoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Pedido pedido = pedidoOpt.get();
        pedido.setCliente(pedidoActualizado.getCliente());
        pedido.setProducto(pedidoActualizado.getProducto());
        pedido.setCantidad(pedidoActualizado.getCantidad());
        pedido.setTotal(pedidoActualizado.getTotal());
        pedido.setEstado(pedidoActualizado.getEstado());
        return ResponseEntity.ok(pedido);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Pedido> actualizarParcial(@PathVariable Long id, @RequestBody Pedido pedidoParcial) {
        Optional<Pedido> pedidoOpt = pedidos.stream().filter(p -> p.getId().equals(id)).findFirst();
        if (pedidoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Pedido pedido = pedidoOpt.get();
        // PATCH especial: solo permite actualizar "estado"
        if (pedidoParcial.getEstado() != null) {
            pedido.setEstado(pedidoParcial.getEstado());
        }
        return ResponseEntity.ok(pedido);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean removed = pedidos.removeIf(p -> p.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}