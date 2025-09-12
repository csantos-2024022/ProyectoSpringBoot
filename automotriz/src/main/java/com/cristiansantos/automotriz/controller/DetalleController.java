package com.cristiansantos.automotriz.controller;

import com.cristiansantos.automotriz.model.Detalle;
import com.cristiansantos.automotriz.service.DetalleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/detalles")
public class DetalleController {

    private final DetalleService detalleService;

    public DetalleController(DetalleService detalleService) {
        this.detalleService = detalleService;
    }

    @GetMapping
    public List<Detalle> getAllDetalles() {
        return detalleService.getAllDetalles();
    }

    @GetMapping("/{codigoDetalles}")
    public ResponseEntity<Detalle> getDetalleByCodigo(@PathVariable Integer codigoDetalles) {
        Optional<Detalle> detalle = detalleService.getDetalleByCodigo(codigoDetalles);
        return detalle.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Detalle> createDetalle(@RequestBody Detalle detalle) {
        Detalle savedDetalle = detalleService.saveDetalle(detalle);
        if (savedDetalle != null) {
            return new ResponseEntity<>(savedDetalle, HttpStatus.CREATED);
        }
        return ResponseEntity.badRequest().build();
    }

    @PutMapping("/{codigoDetalles}")
    public ResponseEntity<Detalle> updateDetalle(@PathVariable Integer codigoDetalles, @RequestBody Detalle detalle) {
        Detalle updatedDetalle = detalleService.updateDetalle(codigoDetalles, detalle);
        if (updatedDetalle != null) {
            return ResponseEntity.ok(updatedDetalle);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{codigoDetalles}")
    public ResponseEntity<Void> deleteDetalle(@PathVariable Integer codigoDetalles) {
        detalleService.deleteDetalle(codigoDetalles);
        return ResponseEntity.noContent().build();
    }
}
