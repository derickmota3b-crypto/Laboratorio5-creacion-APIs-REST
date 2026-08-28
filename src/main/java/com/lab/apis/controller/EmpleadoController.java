package com.lab.apis.controller;

import com.lab.apis.model.Empleado;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final List<Empleado> empleados = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public EmpleadoController() {
        inicializarDatos();
    }

    private void inicializarDatos() {
        empleados.add(new Empleado(idCounter.incrementAndGet(), "Juan Pérez", "Desarrollador Senior", 4500.00, "Tecnología"));
        empleados.add(new Empleado(idCounter.incrementAndGet(), "Laura Sánchez", "Gerente de Proyectos", 5200.00, "Gestión"));
        empleados.add(new Empleado(idCounter.incrementAndGet(), "Miguel Torres", "Diseñador UX/UI", 3800.00, "Diseño"));
        empleados.add(new Empleado(idCounter.incrementAndGet(), "Patricia Ruiz", "Analista de Datos", 4100.00, "Datos"));
        empleados.add(new Empleado(idCounter.incrementAndGet(), "Roberto Gómez", "DevOps Engineer", 4800.00, "Infraestructura"));
    }

    @GetMapping
    public ResponseEntity<List<Empleado>> obtenerTodos() {
        return ResponseEntity.ok(empleados);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerPorId(@PathVariable Long id) {
        Optional<Empleado> empleado = empleados.stream().filter(e -> e.getId().equals(id)).findFirst();
        return empleado.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Empleado> crear(@RequestBody Empleado empleado) {
        if (empleado.getNombre() == null || empleado.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        empleado.setId(idCounter.incrementAndGet());
        empleados.add(empleado);
        return ResponseEntity.status(HttpStatus.CREATED).body(empleado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizarCompleto(@PathVariable Long id, @RequestBody Empleado empleadoActualizado) {
        Optional<Empleado> empleadoOpt = empleados.stream().filter(e -> e.getId().equals(id)).findFirst();
        if (empleadoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Empleado empleado = empleadoOpt.get();
        empleado.setNombre(empleadoActualizado.getNombre());
        empleado.setPuesto(empleadoActualizado.getPuesto());
        empleado.setSalario(empleadoActualizado.getSalario());
        empleado.setDepartamento(empleadoActualizado.getDepartamento());
        return ResponseEntity.ok(empleado);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Empleado> actualizarParcial(@PathVariable Long id, @RequestBody Empleado empleadoParcial) {
        Optional<Empleado> empleadoOpt = empleados.stream().filter(e -> e.getId().equals(id)).findFirst();
        if (empleadoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Empleado empleado = empleadoOpt.get();
        if (empleadoParcial.getNombre() != null) {
            empleado.setNombre(empleadoParcial.getNombre());
        }
        if (empleadoParcial.getPuesto() != null) {
            empleado.setPuesto(empleadoParcial.getPuesto());
        }
        if (empleadoParcial.getSalario() != null) {
            empleado.setSalario(empleadoParcial.getSalario());
        }
        if (empleadoParcial.getDepartamento() != null) {
            empleado.setDepartamento(empleadoParcial.getDepartamento());
        }
        return ResponseEntity.ok(empleado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean removed = empleados.removeIf(e -> e.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}