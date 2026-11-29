
package com.sgiv.videojuegos.schemas;

import com.sgiv.videojuegos.model.Videojuego;
import com.sgiv.videojuegos.model.Categoria;
import com.sgiv.videojuegos.enums.ClasificacionEdad;
import com.sgiv.videojuegos.enums.EstadoProducto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class VideojuegoRequestDTO {

    @NotBlank(message = "El titulo es obligatorio")
    @Size(max = 120, message = "El titulo no debe superar 120 caracteres")
    private String titulo;

    @NotBlank(message = "La plataforma es obligatoria")
    @Size(max = 60, message = "La plataforma no debe superar 60 caracteres")
    private String plataforma;

    @Size(max = 100, message = "El desarrollador no debe superar 100 caracteres")
    private String desarrollador;

    @Min(value = 1970, message = "El anio minimo permitido es 1970")
    @Max(value = 2100, message = "El anio maximo permitido es 2100")
    private Integer anioLanzamiento;

    @NotNull(message = "La clasificacion es obligatoria")
    private ClasificacionEdad clasificacion = ClasificacionEdad.TODOS;

    @NotNull(message = "El precio de compra es obligatorio")
    @PositiveOrZero(message = "El precio de compra no puede ser negativo")
    @Digits(integer = 8, fraction = 2,
            message = "El precio de compra admite 8 enteros y 2 decimales")
    private BigDecimal precioCompra;

    @NotNull(message = "El precio de venta es obligatorio")
    @PositiveOrZero(message = "El precio de venta no puede ser negativo")
    @Digits(integer = 8, fraction = 2,
            message = "El precio de venta admite 8 enteros y 2 decimales")
    private BigDecimal precioVenta;

    @NotNull(message = "El stock actual es obligatorio")
    @PositiveOrZero(message = "El stock actual no puede ser negativo")
    private Integer stockActual = 0;

    @NotNull(message = "El stock minimo es obligatorio")
    @PositiveOrZero(message = "El stock minimo no puede ser negativo")
    private Integer stockMinimo = 3;

    @NotNull(message = "El stock maximo es obligatorio")
    @PositiveOrZero(message = "El stock maximo no puede ser negativo")
    private Integer stockMaximo = 100;

    @NotNull(message = "El estado es obligatorio")
    private EstadoProducto estado = EstadoProducto.ACTIVO;

    @NotNull(message = "Debe seleccionar una categoria")
    @Positive(message = "El ID de la categoria debe ser positivo")
    private Integer idCategoria;

    public VideojuegoRequestDTO() {
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getDesarrollador() {
        return desarrollador;
    }

    public void setDesarrollador(String desarrollador) {
        this.desarrollador = desarrollador;
    }

    public Integer getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public void setAnioLanzamiento(Integer anioLanzamiento) {
        this.anioLanzamiento = anioLanzamiento;
    }

    public ClasificacionEdad getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(ClasificacionEdad clasificacion) {
        this.clasificacion = clasificacion;
    }

    public BigDecimal getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(BigDecimal precioCompra) {
        this.precioCompra = precioCompra;
    }

    public BigDecimal getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(BigDecimal precioVenta) {
        this.precioVenta = precioVenta;
    }

    public Integer getStockActual() {
        return stockActual;
    }

    public void setStockActual(Integer stockActual) {
        this.stockActual = stockActual;
    }

    public Integer getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public Integer getStockMaximo() {
        return stockMaximo;
    }

    public void setStockMaximo(Integer stockMaximo) {
        this.stockMaximo = stockMaximo;
    }

    public EstadoProducto getEstado() {
        return estado;
    }

    public void setEstado(EstadoProducto estado) {
        this.estado = estado;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    // Convertir DTO de entrada a entidad JPA
    public Videojuego toEntity() {

        Videojuego videojuego = new Videojuego();

        videojuego.setTitulo(titulo);
        videojuego.setPlataforma(plataforma);
        videojuego.setDesarrollador(desarrollador);
        videojuego.setAnioLanzamiento(anioLanzamiento);
        videojuego.setClasificacion(clasificacion);
        videojuego.setPrecioCompra(precioCompra);
        videojuego.setPrecioVenta(precioVenta);
        videojuego.setStockActual(stockActual);
        videojuego.setStockMinimo(stockMinimo);
        videojuego.setStockMaximo(stockMaximo);
        videojuego.setEstado(estado);

        Categoria categoria = new Categoria();
        categoria.setIdCategoria(idCategoria);

        videojuego.setCategoria(categoria);

        return videojuego;
    }
}
