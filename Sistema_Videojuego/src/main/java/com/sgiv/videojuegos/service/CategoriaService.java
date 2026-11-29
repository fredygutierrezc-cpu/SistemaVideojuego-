
package com.sgiv.videojuegos.service;

import com.sgiv.videojuegos.model.Categoria;
import com.sgiv.videojuegos.repository.CategoriaRepository;

import com.sgiv.videojuegos.exception.ResourceNotFoundException;
import com.sgiv.videojuegos.exception.ConflictException;
import com.sgiv.videojuegos.exception.BusinessException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(
            CategoriaRepository categoriaRepository) {

        this.categoriaRepository = categoriaRepository;
    }

    // Listar todas las categorias
    public List<Categoria> listar() {

        return categoriaRepository.findAll();
    }

    // Buscar categoria por ID
    public Categoria buscarPorId(Integer id) {

        return categoriaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Categoria no encontrada: " + id));
    }

    // Registrar una nueva categoria
    @Transactional
    public Categoria registrar(Categoria categoria) {

        if (categoria.getNombre() == null
                || categoria.getNombre().isBlank()) {

            throw new BusinessException(
                    "El nombre de la categoria es obligatorio");
        }

        String nombre = categoria.getNombre().trim();

        if (nombre.length() > 60) {

            throw new BusinessException(
                    "El nombre no debe superar los 60 caracteres");
        }

        if (categoriaRepository.existsByNombreIgnoreCase(nombre)) {

            throw new ConflictException(
                    "La categoria ya existe: " + nombre);
        }

        categoria.setIdCategoria(null);
        categoria.setNombre(nombre);

        return categoriaRepository.save(categoria);
    }
}
