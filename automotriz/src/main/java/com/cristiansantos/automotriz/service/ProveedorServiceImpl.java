package com.cristiansantos.automotriz.service;

import com.cristiansantos.automotriz.model.Proveedor;
import com.cristiansantos.automotriz.repository.ProveedorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorServiceImpl(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    public List<Proveedor> getAllProveedores() {
        return proveedorRepository.findAll();
    }

    @Override
    public Optional<Proveedor> getProveedorByCodigo(Integer codigoProveedor) {
        return proveedorRepository.findById(codigoProveedor);
    }

    @Override
    public Proveedor saveProveedor(Proveedor proveedor) {
        return proveedorRepository.save(proveedor);
    }

    @Override
    public Proveedor updateProveedor(Integer codigoProveedor, Proveedor proveedor) {
        Optional<Proveedor> existingProveedor = proveedorRepository.findById(codigoProveedor);
        if (existingProveedor.isPresent()) {
            Proveedor proveedorToUpdate = existingProveedor.get();
            proveedorToUpdate.setNombre(proveedor.getNombre());
            proveedorToUpdate.setDireccion(proveedor.getDireccion());
            proveedorToUpdate.setTelefono(proveedor.getTelefono());
            proveedorToUpdate.setCorreo(proveedor.getCorreo());
            return proveedorRepository.save(proveedorToUpdate);
        }
        return null;
    }

    @Override
    public void deleteProveedor(Integer codigoProveedor) {
        proveedorRepository.deleteById(codigoProveedor);
    }
}
