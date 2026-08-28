package com.lab.apis.controller;

import com.lab.apis.model.Estudiante;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final List<Estudiante> estudiantes = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public EstudianteController() {
        inicializarDatos();
    }

    private void inicializarDatos() {
        estudiantes.add(new Estudiante(idCounter.incrementAndGet(), "María", "González", "Ingeniería de Sistemas", 20));
        estudiantes.add(new Estudiante(idCounter.incrementAndGet(), "Carlos", "Rodríguez", "Medicina", 22));
        estudiantes.add(new Estudiante(idCounter.incrementAndGet(), "Ana", "Martínez", "Derecho", 19));
        estudiantes.add(new Estudiante(idCounter.incrementAndGet(), "Luis", "Fernández", "Arquitectura", 21));
        estudiantes.add(new Estudiante(idCounter.incrementAndGet(), "Sofía", "López", "Psicología", 20));
    }

    @GetMapping
    public ResponseEntity<List<Estudiante>> obtenerTodos() {
        return ResponseEntity.ok(estudiantes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerPorId(@PathVariable Long id) {
        Optional<Estudiante> estudiante = estudiantes.stream().filter(e -> e.getId().equals(id)).findFirst();
        return estudiante.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Estudiante> crear(@RequestBody Estudiante estudiante) {
        if (estudiante.getNombre() == null || estudiante.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        estudiante.setId(idCounter.incrementAndGet());
        estudiantes.add(estudiante);
        return ResponseEntity.status(HttpStatus.CREATED).body(estudiante);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizarCompleto(@PathVariable Long id, @RequestBody Estudiante estudianteActualizado) {
        Optional<Estudiante> estudianteOpt = estudiantes.stream().filter(e -> e.getId().equals(id)).findFirst();
        if (estudianteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Estudiante estudiante = estudianteOpt.get();
        estudiante.setNombre(estudianteActualizado.getNombre());
        estudiante.setApellido(estudianteActualizado.getApellido());
        estudiante.setCarrera(estudianteActualizado.getCarrera());
        estudiante.setEdad(estudianteActualizado.getEdad());
        return ResponseEntity.ok(estudiante);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Estudiante> actualizarParcial(@PathVariable Long id, @RequestBody Estudiante estudianteParcial) {
        Optional<Estudiante> estudianteOpt = estudiantes.stream().filter(e -> e.getId().equals(id)).findFirst();
        if (estudianteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Estudiante estudiante = estudianteOpt.get();
        if (estudianteParcial.getNombre() != null) {
            estudiante.setNombre(estudianteParcial.getNombre());
        }
        if (estudianteParcial.getApellido() != null) {
            estudiante.setApellido(estudianteParcial.getApellido());
        }
        if (estudianteParcial.getCarrera() != null) {
            estudiante.setCarrera(estudianteParcial.getCarrera());
        }
        if (estudianteParcial.getEdad() != null) {
            estudiante.setEdad(estudianteParcial.getEdad());
        }
        return ResponseEntity.ok(estudiante);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean removed = estudiantes.removeIf(e -> e.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}