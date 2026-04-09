package com.genesis.fashion.service;

import com.genesis.fashion.model.Producto;
import com.genesis.fashion.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * EQUIVALENTE AL LABORATORIO:
 * En NetBeans + Java EE esta capa era el EJB Stateless (CustomerFacade)
 * anotado con @Stateless, corriendo dentro del contenedor GlassFish.
 *
 * AQUÍ EN SPRING BOOT:
 * @Service reemplaza @Stateless. Spring gestiona el ciclo de vida
 * de esta clase sin necesidad de un contenedor EJB externo.
 */
@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }
}