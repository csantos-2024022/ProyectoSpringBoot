package com.cristiansantos.automotriz.service;

import com.cristiansantos.automotriz.model.Proveedor;
import java.util.List;
import java.util.Optional;

public interface ProveedorService {
    List<Proveedor> getAllProveedores();
    Optional<Proveedor> getProveedorByCodigo(Integer codigoProveedor);
    Proveedor saveProveedor(Proveedor proveedor);
    Proveedor updateProveedor(Integer codigoProveedor, Proveedor proveedor);
    void deleteProveedor(Integer codigoProveedor);
}
