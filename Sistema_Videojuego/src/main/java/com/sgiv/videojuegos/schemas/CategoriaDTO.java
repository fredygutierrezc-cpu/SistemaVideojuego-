
package com.sgiv.videojuegos.schemas;

import com.sgiv.videojuegos.model.Categoria;

public class CategoriaDTO {

    private final Integer idCategoria;
    private final String nombre;
    private final String descripcion;

    public CategoriaDTO(
            Integer idCategoria,
            String nombre,
            String descripcion) {

        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Convertir entidad JPA a DTO
    public static CategoriaDTO fromEntity(
            Categoria categoria) {

        return new CategoriaDTO(
                categoria.getIdCategoria(),
                categoria.getNombre(),
                categoria.getDescripcion()
        );
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
