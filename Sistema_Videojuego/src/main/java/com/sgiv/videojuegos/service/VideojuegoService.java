
package com.sgiv.videojuegos.service;

import com.sgiv.videojuegos.model.Videojuego;
import com.sgiv.videojuegos.model.Categoria;
import com.sgiv.videojuegos.enums.EstadoProducto;
import com.sgiv.videojuegos.repository.VideojuegoRepository;

import com.sgiv.videojuegos.exception.ResourceNotFoundException;
import com.sgiv.videojuegos.exception.BusinessException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class VideojuegoService {

    private final VideojuegoRepository videojuegoRepository;
    private final CategoriaService categoriaService;

    public VideojuegoService(
            VideojuegoRepository videojuegoRepository,
            CategoriaService categoriaService) {

        this.videojuegoRepository = videojuegoRepository;
        this.categoriaService = categoriaService;
    }

    // Listar todos los videojuegos
    public List<Videojuego> listar() {

        return videojuegoRepository.findAll();
    }

    // Buscar videojuego por ID
    public Videojuego buscarPorId(Integer id) {

        return videojuegoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Videojuego no encontrado: " + id));
    }

    // Registrar videojuego
    @Transactional
    public Videojuego registrar(Videojuego videojuego) {

        validarVideojuego(videojuego);

        Categoria categoria = categoriaService.buscarPorId(
                videojuego.getCategoria().getIdCategoria());

        videojuego.setIdVideojuego(null);
        videojuego.setCategoria(categoria);

        return videojuegoRepository.save(videojuego);
    }

    // Actualizar videojuego
    @Transactional
    public Videojuego actualizar(
            Integer id,
            Videojuego datos) {

        Videojuego existente = buscarPorId(id);

        validarVideojuego(datos);

        Categoria categoria = categoriaService.buscarPorId(
                datos.getCategoria().getIdCategoria());

        existente.setTitulo(datos.getTitulo());
        existente.setPlataforma(datos.getPlataforma());
        existente.setDesarrollador(datos.getDesarrollador());
        existente.setAnioLanzamiento(datos.getAnioLanzamiento());
        existente.setClasificacion(datos.getClasificacion());
        existente.setPrecioCompra(datos.getPrecioCompra());
        existente.setPrecioVenta(datos.getPrecioVenta());
        existente.setStockActual(datos.getStockActual());
        existente.setStockMinimo(datos.getStockMinimo());
        existente.setStockMaximo(datos.getStockMaximo());
        existente.setEstado(datos.getEstado());
        existente.setCategoria(categoria);

        return videojuegoRepository.save(existente);
    }

    // Eliminar videojuego
    @Transactional
    public void eliminar(Integer id) {

        Videojuego videojuego = buscarPorId(id);

        videojuegoRepository.delete(videojuego);
    }

    // Buscar videojuegos por titulo
    public List<Videojuego> buscarPorTitulo(String titulo) {

        return videojuegoRepository
                .findByTituloContainingIgnoreCase(titulo);
    }

    // Filtrar videojuegos por plataforma
    public List<Videojuego> filtrarPorPlataforma(
            String plataforma) {

        return videojuegoRepository
                .findByPlataformaIgnoreCase(plataforma);
    }

    // Filtrar videojuegos por categoria
    public List<Videojuego> filtrarPorCategoria(
            Integer idCategoria) {

        categoriaService.buscarPorId(idCategoria);

        return videojuegoRepository
                .findByCategoria_IdCategoria(idCategoria);
    }

    // Filtrar videojuegos por estado
    public List<Videojuego> filtrarPorEstado(
            EstadoProducto estado) {

        return videojuegoRepository.findByEstado(estado);
    }

    // Listar videojuegos con stock bajo
    public List<Videojuego> listarStockBajo() {

        return videojuegoRepository
                .findVideojuegosConStockBajo();
    }

    // Validaciones de negocio
    private void validarVideojuego(Videojuego videojuego) {

        if (videojuego.getTitulo() == null
                || videojuego.getTitulo().isBlank()) {

            throw new BusinessException(
                    "El titulo es obligatorio");
        }

        if (videojuego.getTitulo().length() > 120) {

            throw new BusinessException(
                    "El titulo no debe superar los 120 caracteres");
        }

        if (videojuego.getPlataforma() == null
                || videojuego.getPlataforma().isBlank()) {

            throw new BusinessException(
                    "La plataforma es obligatoria");
        }

        if (videojuego.getPlataforma().length() > 60) {

            throw new BusinessException(
                    "La plataforma no debe superar los 60 caracteres");
        }

        if (videojuego.getDesarrollador() != null
                && videojuego.getDesarrollador().length() > 100) {

            throw new BusinessException(
                    "El desarrollador no debe superar los 100 caracteres");
        }

        if (videojuego.getAnioLanzamiento() != null
                && (videojuego.getAnioLanzamiento() < 1970
                || videojuego.getAnioLanzamiento() > 2100)) {

            throw new BusinessException(
                    "El anio de lanzamiento debe estar entre 1970 y 2100");
        }

        if (videojuego.getPrecioCompra() == null
                || videojuego.getPrecioCompra()
                        .compareTo(BigDecimal.ZERO) < 0) {

            throw new BusinessException(
                    "El precio de compra no puede ser negativo");
        }

        if (videojuego.getPrecioVenta() == null
                || videojuego.getPrecioVenta()
                        .compareTo(BigDecimal.ZERO) < 0) {

            throw new BusinessException(
                    "El precio de venta no puede ser negativo");
        }

        if (videojuego.getStockActual() == null
                || videojuego.getStockActual() < 0) {

            throw new BusinessException(
                    "El stock actual no puede ser negativo");
        }

        if (videojuego.getStockMinimo() == null
                || videojuego.getStockMinimo() < 0) {

            throw new BusinessException(
                    "El stock minimo no puede ser negativo");
        }

        if (videojuego.getStockMaximo() == null
                || videojuego.getStockMaximo() < 0) {

            throw new BusinessException(
                    "El stock maximo no puede ser negativo");
        }

        if (videojuego.getStockMinimo()
                > videojuego.getStockMaximo()) {

            throw new BusinessException(
                    "El stock minimo no puede superar al stock maximo");
        }

        if (videojuego.getClasificacion() == null) {

            throw new BusinessException(
                    "La clasificacion es obligatoria");
        }

        if (videojuego.getEstado() == null) {

            throw new BusinessException(
                    "El estado es obligatorio");
        }

        if (videojuego.getCategoria() == null
                || videojuego.getCategoria().getIdCategoria() == null) {

            throw new BusinessException(
                    "Debe seleccionar una categoria");
        }
    }
}

