
package com.sgiv.videojuegos.repository;

import com.sgiv.videojuegos.model.Videojuego;
import com.sgiv.videojuegos.enums.EstadoProducto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideojuegoRepository
        extends JpaRepository<Videojuego, Integer> {

    List<Videojuego> findByTituloContainingIgnoreCase(String titulo);

    List<Videojuego> findByPlataformaIgnoreCase(String plataforma);

    List<Videojuego> findByCategoria_IdCategoria(Integer idCategoria);

    List<Videojuego> findByEstado(EstadoProducto estado);

    @Query("SELECT v FROM Videojuego v " +
           "WHERE v.stockActual <= v.stockMinimo")
    List<Videojuego> findVideojuegosConStockBajo();
}
