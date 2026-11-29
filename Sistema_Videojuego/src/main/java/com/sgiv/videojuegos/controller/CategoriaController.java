
package com.sgiv.videojuegos.controller;

import com.sgiv.videojuegos.model.Categoria;
import com.sgiv.videojuegos.schemas.CategoriaDTO;
import com.sgiv.videojuegos.schemas.CategoriaRequestDTO;
import com.sgiv.videojuegos.service.CategoriaService;

import jakarta.validation.Valid;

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

    // POST: Registrar categoria con validacion
    @PostMapping
    public ResponseEntity<CategoriaDTO> registrar(
            @Valid @RequestBody CategoriaRequestDTO request) {

        Categoria nueva =
                categoriaService.registrar(request.toEntity());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(CategoriaDTO.fromEntity(nueva));
    }
}

