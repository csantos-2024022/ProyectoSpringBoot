package com.cristiansantos.automotriz.controller;

import com.cristiansantos.automotriz.model.Proveedor;
import com.cristiansantos.automotriz.service.ProveedorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    private final ProveedorService proveedorService;

    public ProveedorController(ProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public List<Proveedor> getAllProveedores() {
        return proveedorService.getAllProveedores();
    }

    @GetMapping("/{codigoProveedor}")
    public ResponseEntity<Proveedor> getProveedorByCodigo(@PathVariable Integer codigoProveedor) {
        Optional<Proveedor> proveedor = proveedorService.getProveedorByCodigo(codigoProveedor);
        return proveedor.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Proveedor> createProveedor(@RequestBody Proveedor proveedor) {
        Proveedor savedProveedor = proveedorService.saveProveedor(proveedor);
        return new ResponseEntity<>(savedProveedor, HttpStatus.CREATED);
    }

    @PutMapping("/{codigoProveedor}")
    public ResponseEntity<Proveedor> updateProveedor(@PathVariable Integer codigoProveedor, @RequestBody Proveedor proveedor) {
        Proveedor updatedProveedor = proveedorService.updateProveedor(codigoProveedor, proveedor);
        if (updatedProveedor != null) {
            return ResponseEntity.ok(updatedProveedor);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{codigoProveedor}")
    public ResponseEntity<Void> deleteProveedor(@PathVariable Integer codigoProveedor) {
        proveedorService.deleteProveedor(codigoProveedor);
        return ResponseEntity.noContent().build();
    }
}
