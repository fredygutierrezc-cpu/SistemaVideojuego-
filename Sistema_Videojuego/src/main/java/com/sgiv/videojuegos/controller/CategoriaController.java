
package com.sgiv.videojuegos.controller;

import com.sgiv.videojuegos.model.Categoria;
import com.sgiv.videojuegos.schemas.CategoriaDTO;
import com.sgiv.videojuegos.service.CategoriaService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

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
    public ResponseEntity<List<CategoriaDTO>> listar() {

        List<CategoriaDTO> categorias = categoriaService
                .listar()
                .stream()
                .map(CategoriaDTO::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(categorias);
    }

    // GET: Buscar categoria por ID
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> buscarPorId(
            @PathVariable Integer id) {

        Categoria categoria =
                categoriaService.buscarPorId(id);

        return ResponseEntity.ok(
                CategoriaDTO.fromEntity(categoria));
    }

    // POST: Registrar categoria
    @PostMapping
    public ResponseEntity<CategoriaDTO> registrar(
            @RequestBody Categoria categoria) {

        Categoria nueva =
                categoriaService.registrar(categoria);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(CategoriaDTO.fromEntity(nueva));
    }
}

