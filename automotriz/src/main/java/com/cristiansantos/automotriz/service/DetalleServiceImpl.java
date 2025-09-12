package com.cristiansantos.automotriz.service;

import com.cristiansantos.automotriz.model.Detalle;
import com.cristiansantos.automotriz.model.Producto;
import com.cristiansantos.automotriz.repository.DetalleRepository;
import com.cristiansantos.automotriz.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DetalleServiceImpl implements DetalleService {

    private final DetalleRepository detalleRepository;
    private final ProductoRepository productoRepository;

    public DetalleServiceImpl(DetalleRepository detalleRepository, ProductoRepository productoRepository) {
        this.detalleRepository = detalleRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Detalle> getAllDetalles() {
        return detalleRepository.findAll();
    }

    @Override
    public Optional<Detalle> getDetalleByCodigo(Integer codigoDetalles) {
        return detalleRepository.findById(codigoDetalles);
    }

    @Override
    public Detalle saveDetalle(Detalle detalle) {
        if (detalle.getProducto() != null && productoRepository.existsById(detalle.getProducto().getCodigoProductos())) {
            return detalleRepository.save(detalle);
        }
        return null;
    }

    @Override
    public Detalle updateDetalle(Integer codigoDetalles, Detalle detalle) {
        Optional<Detalle> existingDetalle = detalleRepository.findById(codigoDetalles);
        if (existingDetalle.isPresent()) {
            Detalle detalleToUpdate = existingDetalle.get();
            if (detalle.getProducto() != null && productoRepository.existsById(detalle.getProducto().getCodigoProductos())) {
                detalleToUpdate.setProducto(detalle.getProducto());
            } else {
                return null;
            }
            detalleToUpdate.setCantidad(detalle.getCantidad());
            detalleToUpdate.setPrecio(detalle.getPrecio());
            return detalleRepository.save(detalleToUpdate);
        }
        return null;
    }

    @Override
    public void deleteDetalle(Integer codigoDetalles) {
        detalleRepository.deleteById(codigoDetalles);
    }
}
