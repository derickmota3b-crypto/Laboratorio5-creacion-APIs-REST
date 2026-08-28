package com.lab.apis.controller;

import com.lab.apis.model.Vehiculo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    private final List<Vehiculo> vehiculos = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public VehiculoController() {
        inicializarDatos();
    }

    private void inicializarDatos() {
        vehiculos.add(new Vehiculo(idCounter.incrementAndGet(), "Toyota", "Corolla", 2022, 25000.00));
        vehiculos.add(new Vehiculo(idCounter.incrementAndGet(), "Honda", "Civic", 2023, 27000.00));
        vehiculos.add(new Vehiculo(idCounter.incrementAndGet(), "Ford", "Mustang", 2021, 45000.00));
        vehiculos.add(new Vehiculo(idCounter.incrementAndGet(), "Chevrolet", "Camaro", 2022, 42000.00));
        vehiculos.add(new Vehiculo(idCounter.incrementAndGet(), "Volkswagen", "Golf", 2023, 28000.00));
    }

    @GetMapping
    public ResponseEntity<List<Vehiculo>> obtenerTodos() {
        return ResponseEntity.ok(vehiculos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> obtenerPorId(@PathVariable Long id) {
        Optional<Vehiculo> vehiculo = vehiculos.stream().filter(v -> v.getId().equals(id)).findFirst();
        return vehiculo.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Vehiculo> crear(@RequestBody Vehiculo vehiculo) {
        if (vehiculo.getMarca() == null || vehiculo.getMarca().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        vehiculo.setId(idCounter.incrementAndGet());
        vehiculos.add(vehiculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizarCompleto(@PathVariable Long id, @RequestBody Vehiculo vehiculoActualizado) {
        Optional<Vehiculo> vehiculoOpt = vehiculos.stream().filter(v -> v.getId().equals(id)).findFirst();
        if (vehiculoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Vehiculo vehiculo = vehiculoOpt.get();
        vehiculo.setMarca(vehiculoActualizado.getMarca());
        vehiculo.setModelo(vehiculoActualizado.getModelo());
        vehiculo.setAnio(vehiculoActualizado.getAnio());
        vehiculo.setPrecio(vehiculoActualizado.getPrecio());
        return ResponseEntity.ok(vehiculo);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizarParcial(@PathVariable Long id, @RequestBody Vehiculo vehiculoParcial) {
        Optional<Vehiculo> vehiculoOpt = vehiculos.stream().filter(v -> v.getId().equals(id)).findFirst();
        if (vehiculoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Vehiculo vehiculo = vehiculoOpt.get();
        if (vehiculoParcial.getMarca() != null) {
            vehiculo.setMarca(vehiculoParcial.getMarca());
        }
        if (vehiculoParcial.getModelo() != null) {
            vehiculo.setModelo(vehiculoParcial.getModelo());
        }
        if (vehiculoParcial.getAnio() != null) {
            vehiculo.setAnio(vehiculoParcial.getAnio());
        }
        if (vehiculoParcial.getPrecio() != null) {
            vehiculo.setPrecio(vehiculoParcial.getPrecio());
        }
        return ResponseEntity.ok(vehiculo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean removed = vehiculos.removeIf(v -> v.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}