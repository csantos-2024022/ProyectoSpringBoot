package com.cristiansantos.automotriz.repository;

import com.cristiansantos.automotriz.model.Detalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleRepository extends JpaRepository<Detalle, Integer> {

}
