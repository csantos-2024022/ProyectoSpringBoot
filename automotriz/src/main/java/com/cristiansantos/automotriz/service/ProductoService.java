package com.cristiansantos.automotriz.service;

import com.cristiansantos.automotriz.model.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> getAllProductos();
    Optional<Producto> getProductoByCodigo(Integer codigoProductos);
    Producto saveProducto(Producto producto);
    Producto updateProducto(Integer codigoProductos, Producto producto);
    void deleteProducto(Integer codigoProductos);
}
