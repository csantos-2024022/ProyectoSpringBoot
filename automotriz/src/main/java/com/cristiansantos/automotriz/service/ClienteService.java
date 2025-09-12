package com.cristiansantos.automotriz.service;

import com.cristiansantos.automotriz.model.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteService {
    List<Cliente> getAllClientes();
    Optional<Cliente> getClienteByCodigo(Integer codigoCliente);
    Cliente saveCliente(Cliente cliente);
    Cliente updateCliente(Integer codigoCliente, Cliente cliente);
    void deleteCliente(Integer codigoCliente);
}
