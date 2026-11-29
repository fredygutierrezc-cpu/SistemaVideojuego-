
package com.sgiv.videojuegos.controller;

import com.sgiv.videojuegos.model.Videojuego;
import com.sgiv.videojuegos.enums.EstadoProducto;
import com.sgiv.videojuegos.service.VideojuegoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videojuegos")
public class VideojuegoController {

    private final VideojuegoService videojuegoService;

    public VideojuegoController(
            VideojuegoService videojuegoService) {
        this.videojuegoService = videojuegoService;
    }

    // GET: Listar videojuegos
    @GetMapping
    public ResponseEntity<List<Videojuego>> listar() {

        return ResponseEntity.ok(
                videojuegoService.listar());
    }

    // GET: Buscar videojuego por ID
    @GetMapping("/{id}")
    public ResponseEntity<Videojuego> buscarPorId(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                videojuegoService.buscarPorId(id));
    }

    // POST: Registrar videojuego
    @PostMapping
    public ResponseEntity<Videojuego> registrar(
            @RequestBody Videojuego videojuego) {

        Videojuego nuevo =
                videojuegoService.registrar(videojuego);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevo);
    }

    // PUT: Actualizar videojuego
    @PutMapping("/{id}")
    public ResponseEntity<Videojuego> actualizar(
            @PathVariable Integer id,
            @RequestBody Videojuego videojuego) {

        return ResponseEntity.ok(
                videojuegoService.actualizar(id, videojuego));
    }

    // DELETE: Eliminar videojuego
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Integer id) {

        videojuegoService.eliminar(id);

        return ResponseEntity.noContent().build();
    }

    // GET: Buscar por titulo
    @GetMapping("/buscar")
    public ResponseEntity<List<Videojuego>> buscarPorTitulo(
            @RequestParam String titulo) {

        return ResponseEntity.ok(
                videojuegoService.buscarPorTitulo(titulo));
    }

    // GET: Filtrar por plataforma
    @GetMapping("/plataforma/{plataforma}")
    public ResponseEntity<List<Videojuego>> filtrarPorPlataforma(
            @PathVariable String plataforma) {

        return ResponseEntity.ok(
                videojuegoService.filtrarPorPlataforma(plataforma));
    }

    // GET: Filtrar por categoria
    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<Videojuego>> filtrarPorCategoria(
            @PathVariable Integer idCategoria) {

        return ResponseEntity.ok(
                videojuegoService.filtrarPorCategoria(idCategoria));
    }

    // GET: Filtrar por estado
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Videojuego>> filtrarPorEstado(
            @PathVariable EstadoProducto estado) {

        return ResponseEntity.ok(
                videojuegoService.filtrarPorEstado(estado));
    }

    // GET: Consultar alertas de stock bajo
    @GetMapping("/alertas/stock-bajo")
    public ResponseEntity<List<Videojuego>> listarStockBajo() {

        return ResponseEntity.ok(
                videojuegoService.listarStockBajo());
    }
}
