
package com.sgiv.videojuegos.controller;

import com.sgiv.videojuegos.model.Categoria;
import com.sgiv.videojuegos.service.CategoriaService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(
            CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // GET: Listar categorias
    @GetMapping
    public ResponseEntity<List<Categoria>> listar() {

        return ResponseEntity.ok(
                categoriaService.listar());
    }

    // GET: Buscar categoria por ID
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> buscarPorId(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                categoriaService.buscarPorId(id));
    }

    // POST: Registrar categoria
    @PostMapping
    public ResponseEntity<Categoria> registrar(
            @RequestBody Categoria categoria) {

        Categoria nueva = categoriaService.registrar(categoria);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nueva);
    }
}
