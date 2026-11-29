
package com.sgiv.videojuegos.controller;

import com.sgiv.videojuegos.model.Videojuego;
import com.sgiv.videojuegos.enums.EstadoProducto;
import com.sgiv.videojuegos.schemas.VideojuegoDTO;
import com.sgiv.videojuegos.schemas.VideojuegoRequestDTO;
import com.sgiv.videojuegos.service.VideojuegoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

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
    public ResponseEntity<List<VideojuegoDTO>> listar() {

        return ResponseEntity.ok(
                convertirLista(videojuegoService.listar()));
    }

    // GET: Buscar videojuego por ID
    @GetMapping("/{id}")
    public ResponseEntity<VideojuegoDTO> buscarPorId(
            @PathVariable Integer id) {

        Videojuego videojuego =
                videojuegoService.buscarPorId(id);

        return ResponseEntity.ok(
                VideojuegoDTO.fromEntity(videojuego));
    }

    // POST: Registrar videojuego con validacion
    @PostMapping
    public ResponseEntity<VideojuegoDTO> registrar(
            @Valid @RequestBody VideojuegoRequestDTO request) {

        Videojuego nuevo =
                videojuegoService.registrar(request.toEntity());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(VideojuegoDTO.fromEntity(nuevo));
    }

    // PUT: Actualizar videojuego con validacion
    @PutMapping("/{id}")
    public ResponseEntity<VideojuegoDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody VideojuegoRequestDTO request) {

        Videojuego actualizado =
                videojuegoService.actualizar(
                        id, request.toEntity());

        return ResponseEntity.ok(
                VideojuegoDTO.fromEntity(actualizado));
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
    public ResponseEntity<List<VideojuegoDTO>> buscarPorTitulo(
            @RequestParam String titulo) {

        return ResponseEntity.ok(
                convertirLista(
                        videojuegoService.buscarPorTitulo(titulo)));
    }

    // GET: Filtrar por plataforma
    @GetMapping("/plataforma/{plataforma}")
    public ResponseEntity<List<VideojuegoDTO>> filtrarPorPlataforma(
            @PathVariable String plataforma) {

        return ResponseEntity.ok(
                convertirLista(
                        videojuegoService.filtrarPorPlataforma(plataforma)));
    }

    // GET: Filtrar por categoria
    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<VideojuegoDTO>> filtrarPorCategoria(
            @PathVariable Integer idCategoria) {

        return ResponseEntity.ok(
                convertirLista(
                        videojuegoService.filtrarPorCategoria(idCategoria)));
    }

    // GET: Filtrar por estado
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<VideojuegoDTO>> filtrarPorEstado(
            @PathVariable EstadoProducto estado) {

        return ResponseEntity.ok(
                convertirLista(
                        videojuegoService.filtrarPorEstado(estado)));
    }

    // GET: Consultar alertas de stock bajo
    @GetMapping("/alertas/stock-bajo")
    public ResponseEntity<List<VideojuegoDTO>> listarStockBajo() {

        return ResponseEntity.ok(
                convertirLista(
                        videojuegoService.listarStockBajo()));
    }

    // Convertir entidades JPA a DTOs de salida
    private List<VideojuegoDTO> convertirLista(
            List<Videojuego> videojuegos) {

        return videojuegos
                .stream()
                .map(VideojuegoDTO::fromEntity)
                .collect(Collectors.toList());
    }
}

