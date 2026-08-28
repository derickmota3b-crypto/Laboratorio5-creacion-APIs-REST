package com.lab.apis.controller;

import com.lab.apis.model.Cliente;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final List<Cliente> clientes = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public ClienteController() {
        inicializarDatos();
    }

    private void inicializarDatos() {
        clientes.add(new Cliente(idCounter.incrementAndGet(), "Andrea", "Morales", "andrea.morales@email.com", "+503 7234-5678"));
        clientes.add(new Cliente(idCounter.incrementAndGet(), "José", "Ramírez", "jose.ramirez@email.com", "+503 6123-4567"));
        clientes.add(new Cliente(idCounter.incrementAndGet(), "Carmen", "Vásquez", "carmen.vasquez@email.com", "+503 7845-6789"));
        clientes.add(new Cliente(idCounter.incrementAndGet(), "Diego", "Castillo", "diego.castillo@email.com", "+503 6789-0123"));
        clientes.add(new Cliente(idCounter.incrementAndGet(), "Elena", "Herrera", "elena.herrera@email.com", "+503 7456-7890"));
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> obtenerTodos() {
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable Long id) {
        Optional<Cliente> cliente = clientes.stream().filter(c -> c.getId().equals(id)).findFirst();
        return cliente.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Cliente> crear(@RequestBody Cliente cliente) {
        if (cliente.getNombre() == null || cliente.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        cliente.setId(idCounter.incrementAndGet());
        clientes.add(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCompleto(@PathVariable Long id, @RequestBody Cliente clienteActualizado) {
        Optional<Cliente> clienteOpt = clientes.stream().filter(c -> c.getId().equals(id)).findFirst();
        if (clienteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Cliente cliente = clienteOpt.get();
        cliente.setNombre(clienteActualizado.getNombre());
        cliente.setApellido(clienteActualizado.getApellido());
        cliente.setCorreo(clienteActualizado.getCorreo());
        cliente.setTelefono(clienteActualizado.getTelefono());
        return ResponseEntity.ok(cliente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Cliente> actualizarParcial(@PathVariable Long id, @RequestBody Cliente clienteParcial) {
        Optional<Cliente> clienteOpt = clientes.stream().filter(c -> c.getId().equals(id)).findFirst();
        if (clienteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Cliente cliente = clienteOpt.get();
        if (clienteParcial.getNombre() != null) {
            cliente.setNombre(clienteParcial.getNombre());
        }
        if (clienteParcial.getApellido() != null) {
            cliente.setApellido(clienteParcial.getApellido());
        }
        if (clienteParcial.getCorreo() != null) {
            cliente.setCorreo(clienteParcial.getCorreo());
        }
        if (clienteParcial.getTelefono() != null) {
            cliente.setTelefono(clienteParcial.getTelefono());
        }
        return ResponseEntity.ok(cliente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean removed = clientes.removeIf(c -> c.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}