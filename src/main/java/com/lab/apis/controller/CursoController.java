package com.lab.apis.controller;

import com.lab.apis.model.Curso;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final List<Curso> cursos = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public CursoController() {
        inicializarDatos();
    }

    private void inicializarDatos() {
        cursos.add(new Curso(idCounter.incrementAndGet(), "Programación Java", "Fundamentos de Java y POO", 6, "Presencial"));
        cursos.add(new Curso(idCounter.incrementAndGet(), "Bases de Datos SQL", "Diseño y consulta de bases de datos relacionales", 5, "Virtual"));
        cursos.add(new Curso(idCounter.incrementAndGet(), "Desarrollo Web Full Stack", "Frontend y Backend con tecnologías modernas", 8, "Híbrido"));
        cursos.add(new Curso(idCounter.incrementAndGet(), "Inteligencia Artificial", "Machine Learning y Deep Learning", 7, "Virtual"));
        cursos.add(new Curso(idCounter.incrementAndGet(), "Ciberseguridad", "Fundamentos de seguridad informática", 5, "Presencial"));
    }

    @GetMapping
    public ResponseEntity<List<Curso>> obtenerTodos() {
        return ResponseEntity.ok(cursos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtenerPorId(@PathVariable Long id) {
        Optional<Curso> curso = cursos.stream().filter(c -> c.getId().equals(id)).findFirst();
        return curso.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Curso> crear(@RequestBody Curso curso) {
        if (curso.getNombre() == null || curso.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        curso.setId(idCounter.incrementAndGet());
        cursos.add(curso);
        return ResponseEntity.status(HttpStatus.CREATED).body(curso);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizarCompleto(@PathVariable Long id, @RequestBody Curso cursoActualizado) {
        Optional<Curso> cursoOpt = cursos.stream().filter(c -> c.getId().equals(id)).findFirst();
        if (cursoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Curso curso = cursoOpt.get();
        curso.setNombre(cursoActualizado.getNombre());
        curso.setDescripcion(cursoActualizado.getDescripcion());
        curso.setCreditos(cursoActualizado.getCreditos());
        curso.setModalidad(cursoActualizado.getModalidad());
        return ResponseEntity.ok(curso);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Curso> actualizarParcial(@PathVariable Long id, @RequestBody Curso cursoParcial) {
        Optional<Curso> cursoOpt = cursos.stream().filter(c -> c.getId().equals(id)).findFirst();
        if (cursoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Curso curso = cursoOpt.get();
        if (cursoParcial.getNombre() != null) {
            curso.setNombre(cursoParcial.getNombre());
        }
        if (cursoParcial.getDescripcion() != null) {
            curso.setDescripcion(cursoParcial.getDescripcion());
        }
        if (cursoParcial.getCreditos() != null) {
            curso.setCreditos(cursoParcial.getCreditos());
        }
        if (cursoParcial.getModalidad() != null) {
            curso.setModalidad(cursoParcial.getModalidad());
        }
        return ResponseEntity.ok(curso);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean removed = cursos.removeIf(c -> c.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}