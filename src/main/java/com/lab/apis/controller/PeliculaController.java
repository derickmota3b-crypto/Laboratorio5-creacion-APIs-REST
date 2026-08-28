package com.lab.apis.controller;

import com.lab.apis.model.Pelicula;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private final List<Pelicula> peliculas = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public PeliculaController() {
        inicializarDatos();
    }

    private void inicializarDatos() {
        peliculas.add(new Pelicula(idCounter.incrementAndGet(), "El Padrino", "Francis Ford Coppola", "Drama/Crimen", 1972));
        peliculas.add(new Pelicula(idCounter.incrementAndGet(), "Interestelar", "Christopher Nolan", "Ciencia Ficción", 2014));
        peliculas.add(new Pelicula(idCounter.incrementAndGet(), "Parásitos", "Bong Joon-ho", "Thriller/Drama", 2019));
        peliculas.add(new Pelicula(idCounter.incrementAndGet(), "La La Land", "Damien Chazelle", "Musical/Romance", 2016));
        peliculas.add(new Pelicula(idCounter.incrementAndGet(), "El Caballero de la Noche", "Christopher Nolan", "Acción/Crimen", 2008));
    }

    @GetMapping
    public ResponseEntity<List<Pelicula>> obtenerTodos() {
        return ResponseEntity.ok(peliculas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtenerPorId(@PathVariable Long id) {
        Optional<Pelicula> pelicula = peliculas.stream().filter(p -> p.getId().equals(id)).findFirst();
        return pelicula.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pelicula> crear(@RequestBody Pelicula pelicula) {
        if (pelicula.getTitulo() == null || pelicula.getTitulo().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        pelicula.setId(idCounter.incrementAndGet());
        peliculas.add(pelicula);
        return ResponseEntity.status(HttpStatus.CREATED).body(pelicula);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> actualizarCompleto(@PathVariable Long id, @RequestBody Pelicula peliculaActualizada) {
        Optional<Pelicula> peliculaOpt = peliculas.stream().filter(p -> p.getId().equals(id)).findFirst();
        if (peliculaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Pelicula pelicula = peliculaOpt.get();
        pelicula.setTitulo(peliculaActualizada.getTitulo());
        pelicula.setDirector(peliculaActualizada.getDirector());
        pelicula.setGenero(peliculaActualizada.getGenero());
        pelicula.setAnio(peliculaActualizada.getAnio());
        return ResponseEntity.ok(pelicula);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Pelicula> actualizarParcial(@PathVariable Long id, @RequestBody Pelicula peliculaParcial) {
        Optional<Pelicula> peliculaOpt = peliculas.stream().filter(p -> p.getId().equals(id)).findFirst();
        if (peliculaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Pelicula pelicula = peliculaOpt.get();
        if (peliculaParcial.getTitulo() != null) {
            pelicula.setTitulo(peliculaParcial.getTitulo());
        }
        if (peliculaParcial.getDirector() != null) {
            pelicula.setDirector(peliculaParcial.getDirector());
        }
        if (peliculaParcial.getGenero() != null) {
            pelicula.setGenero(peliculaParcial.getGenero());
        }
        if (peliculaParcial.getAnio() != null) {
            pelicula.setAnio(peliculaParcial.getAnio());
        }
        return ResponseEntity.ok(pelicula);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean removed = peliculas.removeIf(p -> p.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}