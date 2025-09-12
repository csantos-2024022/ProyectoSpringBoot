package com.cristiansantos.automotriz.controller;

import com.cristiansantos.automotriz.model.Producto;
import com.cristiansantos.automotriz.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> getAllProductos() {
        return productoService.getAllProductos();
    }

    @GetMapping("/{codigoProductos}")
    public ResponseEntity<Producto> getProductoByCodigo(@PathVariable Integer codigoProductos) {
        Optional<Producto> producto = productoService.getProductoByCodigo(codigoProductos);
        return producto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Producto> createProducto(@RequestBody Producto producto) {
        Producto savedProducto = productoService.saveProducto(producto);
        return new ResponseEntity<>(savedProducto, HttpStatus.CREATED);
    }

    @PutMapping("/{codigoProductos}")
    public ResponseEntity<Producto> updateProducto(@PathVariable Integer codigoProductos, @RequestBody Producto producto) {
        Producto updatedProducto = productoService.updateProducto(codigoProductos, producto);
        if (updatedProducto != null) {
            return ResponseEntity.ok(updatedProducto);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{codigoProductos}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Integer codigoProductos) {
        productoService.deleteProducto(codigoProductos);
        return ResponseEntity.noContent().build();
    }
}
