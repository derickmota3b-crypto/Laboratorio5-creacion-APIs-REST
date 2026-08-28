package com.lab.apis.controller;

import com.lab.apis.model.Tarea;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final List<Tarea> tareas = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public TareaController() {
        inicializarDatos();
    }

    private void inicializarDatos() {
        tareas.add(new Tarea(idCounter.incrementAndGet(), "Completar informe mensual", "Redactar y enviar el informe de ventas", "Alta", false));
        tareas.add(new Tarea(idCounter.incrementAndGet(), "Reunión con cliente", "Preparar presentación para reunión del viernes", "Media", false));
        tareas.add(new Tarea(idCounter.incrementAndGet(), "Actualizar documentación", "Actualizar manuales de usuario", "Baja", true));
        tareas.add(new Tarea(idCounter.incrementAndGet(), "Code review", "Revisar pull requests del equipo", "Alta", false));
        tareas.add(new Tarea(idCounter.incrementAndGet(), "Backup de base de datos", "Realizar respaldo semanal", "Media", true));
    }

    @GetMapping
    public ResponseEntity<List<Tarea>> obtenerTodos() {
        return ResponseEntity.ok(tareas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerPorId(@PathVariable Long id) {
        Optional<Tarea> tarea = tareas.stream().filter(t -> t.getId().equals(id)).findFirst();
        return tarea.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Tarea> crear(@RequestBody Tarea tarea) {
        if (tarea.getTitulo() == null || tarea.getTitulo().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        tarea.setId(idCounter.incrementAndGet());
        tareas.add(tarea);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarea);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizarCompleto(@PathVariable Long id, @RequestBody Tarea tareaActualizada) {
        Optional<Tarea> tareaOpt = tareas.stream().filter(t -> t.getId().equals(id)).findFirst();
        if (tareaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Tarea tarea = tareaOpt.get();
        tarea.setTitulo(tareaActualizada.getTitulo());
        tarea.setDescripcion(tareaActualizada.getDescripcion());
        tarea.setPrioridad(tareaActualizada.getPrioridad());
        tarea.setCompletada(tareaActualizada.getCompletada());
        return ResponseEntity.ok(tarea);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Tarea> actualizarParcial(@PathVariable Long id, @RequestBody Tarea tareaParcial) {
        Optional<Tarea> tareaOpt = tareas.stream().filter(t -> t.getId().equals(id)).findFirst();
        if (tareaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Tarea tarea = tareaOpt.get();
        // PATCH especial: solo permite actualizar "completada"
        if (tareaParcial.getCompletada() != null) {
            tarea.setCompletada(tareaParcial.getCompletada());
        }
        return ResponseEntity.ok(tarea);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean removed = tareas.removeIf(t -> t.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}