
package com.sgiv.videojuegos.schemas;

import com.sgiv.videojuegos.model.Videojuego;
import com.sgiv.videojuegos.enums.ClasificacionEdad;
import com.sgiv.videojuegos.enums.EstadoProducto;

import java.math.BigDecimal;

public class VideojuegoDTO {

    private final Integer idVideojuego;
    private final String titulo;
    private final String plataforma;
    private final String desarrollador;
    private final Integer anioLanzamiento;
    private final ClasificacionEdad clasificacion;
    private final BigDecimal precioCompra;
    private final BigDecimal precioVenta;
    private final Integer stockActual;
    private final Integer stockMinimo;
    private final Integer stockMaximo;
    private final EstadoProducto estado;
    private final Integer idCategoria;
    private final String nombreCategoria;

    public VideojuegoDTO(
            Integer idVideojuego,
            String titulo,
            String plataforma,
            String desarrollador,
            Integer anioLanzamiento,
            ClasificacionEdad clasificacion,
            BigDecimal precioCompra,
            BigDecimal precioVenta,
            Integer stockActual,
            Integer stockMinimo,
            Integer stockMaximo,
            EstadoProducto estado,
            Integer idCategoria,
            String nombreCategoria) {

        this.idVideojuego = idVideojuego;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.desarrollador = desarrollador;
        this.anioLanzamiento = anioLanzamiento;
        this.clasificacion = clasificacion;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.stockMaximo = stockMaximo;
        this.estado = estado;
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
    }

    // Convertir entidad JPA a DTO
    public static VideojuegoDTO fromEntity(
            Videojuego videojuego) {

        return new VideojuegoDTO(
                videojuego.getIdVideojuego(),
                videojuego.getTitulo(),
                videojuego.getPlataforma(),
                videojuego.getDesarrollador(),
                videojuego.getAnioLanzamiento(),
                videojuego.getClasificacion(),
                videojuego.getPrecioCompra(),
                videojuego.getPrecioVenta(),
                videojuego.getStockActual(),
                videojuego.getStockMinimo(),
                videojuego.getStockMaximo(),
                videojuego.getEstado(),
                videojuego.getCategoria().getIdCategoria(),
                videojuego.getCategoria().getNombre()
        );
    }

    public Integer getIdVideojuego() {
        return idVideojuego;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public String getDesarrollador() {
        return desarrollador;
    }

    public Integer getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public ClasificacionEdad getClasificacion() {
        return clasificacion;
    }

    public BigDecimal getPrecioCompra() {
        return precioCompra;
    }

    public BigDecimal getPrecioVenta() {
        return precioVenta;
    }

    public Integer getStockActual() {
        return stockActual;
    }

    public Integer getStockMinimo() {
        return stockMinimo;
    }

    public Integer getStockMaximo() {
        return stockMaximo;
    }

    public EstadoProducto getEstado() {
        return estado;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }
}
