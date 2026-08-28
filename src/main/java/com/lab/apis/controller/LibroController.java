package com.lab.apis.controller;

import com.lab.apis.model.Libro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final List<Libro> libros = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public LibroController() {
        inicializarDatos();
    }

    private void inicializarDatos() {
        libros.add(new Libro(idCounter.incrementAndGet(), "Cien años de soledad", "Gabriel García Márquez", "Realismo mágico", 24.99));
        libros.add(new Libro(idCounter.incrementAndGet(), "1984", "George Orwell", "Distopía", 18.50));
        libros.add(new Libro(idCounter.incrementAndGet(), "El principito", "Antoine de Saint-Exupéry", "Fábula", 15.99));
        libros.add(new Libro(idCounter.incrementAndGet(), "Don Quijote de la Mancha", "Miguel de Cervantes", "Novela clásica", 29.99));
        libros.add(new Libro(idCounter.incrementAndGet(), "Crónica de una muerte anunciada", "Gabriel García Márquez", "Novela", 22.00));
    }

    @GetMapping
    public ResponseEntity<List<Libro>> obtenerTodos() {
        return ResponseEntity.ok(libros);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        Optional<Libro> libro = libros.stream().filter(l -> l.getId().equals(id)).findFirst();
        return libro.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Libro> crear(@RequestBody Libro libro) {
        if (libro.getTitulo() == null || libro.getTitulo().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        libro.setId(idCounter.incrementAndGet());
        libros.add(libro);
        return ResponseEntity.status(HttpStatus.CREATED).body(libro);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizarCompleto(@PathVariable Long id, @RequestBody Libro libroActualizado) {
        Optional<Libro> libroOpt = libros.stream().filter(l -> l.getId().equals(id)).findFirst();
        if (libroOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Libro libro = libroOpt.get();
        libro.setTitulo(libroActualizado.getTitulo());
        libro.setAutor(libroActualizado.getAutor());
        libro.setGenero(libroActualizado.getGenero());
        libro.setPrecio(libroActualizado.getPrecio());
        return ResponseEntity.ok(libro);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Libro> actualizarParcial(@PathVariable Long id, @RequestBody Libro libroParcial) {
        Optional<Libro> libroOpt = libros.stream().filter(l -> l.getId().equals(id)).findFirst();
        if (libroOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Libro libro = libroOpt.get();
        if (libroParcial.getTitulo() != null) {
            libro.setTitulo(libroParcial.getTitulo());
        }
        if (libroParcial.getAutor() != null) {
            libro.setAutor(libroParcial.getAutor());
        }
        if (libroParcial.getGenero() != null) {
            libro.setGenero(libroParcial.getGenero());
        }
        if (libroParcial.getPrecio() != null) {
            libro.setPrecio(libroParcial.getPrecio());
        }
        return ResponseEntity.ok(libro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean removed = libros.removeIf(l -> l.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}