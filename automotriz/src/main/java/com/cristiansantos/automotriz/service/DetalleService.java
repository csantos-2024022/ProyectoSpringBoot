package com.cristiansantos.automotriz.service;

import com.cristiansantos.automotriz.model.Detalle;
import java.util.List;
import java.util.Optional;

public interface DetalleService {
    List<Detalle> getAllDetalles();
    Optional<Detalle> getDetalleByCodigo(Integer codigoDetalles);
    Detalle saveDetalle(Detalle detalle);
    Detalle updateDetalle(Integer codigoDetalles, Detalle detalle);
    void deleteDetalle(Integer codigoDetalles);
}
