package com.cristiansantos.automotriz.service;

import com.cristiansantos.automotriz.model.Producto;
import com.cristiansantos.automotriz.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    }

    @Override
    public Optional<Producto> getProductoByCodigo(Integer codigoProductos) {
        return productoRepository.findById(codigoProductos);
    }

    @Override
    public Producto saveProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public Producto updateProducto(Integer codigoProductos, Producto producto) {
        Optional<Producto> existingProducto = productoRepository.findById(codigoProductos);
        if (existingProducto.isPresent()) {
            Producto productoToUpdate = existingProducto.get();
            productoToUpdate.setNombre(producto.getNombre());
            productoToUpdate.setDescripcion(producto.getDescripcion());
            productoToUpdate.setPrecio(producto.getPrecio());
            productoToUpdate.setStock(producto.getStock());
            return productoRepository.save(productoToUpdate);
        }
        return null;
    }

    @Override
    public void deleteProducto(Integer codigoProductos) {
        productoRepository.deleteById(codigoProductos);
    }
}
