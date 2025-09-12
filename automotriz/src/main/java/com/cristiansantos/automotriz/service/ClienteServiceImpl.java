package com.cristiansantos.automotriz.service;

import com.cristiansantos.automotriz.model.Cliente;
import com.cristiansantos.automotriz.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<Cliente> getAllClientes() {
        return clienteRepository.findAll();
    }

    @Override
    public Optional<Cliente> getClienteByCodigo(Integer codigoCliente) {
        return clienteRepository.findById(codigoCliente);
    }

    @Override
    public Cliente saveCliente(Cliente cliente) {
        if (clienteRepository.findByCorreo(cliente.getCorreo()).isPresent()) {
            return null;
        }
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente updateCliente(Integer codigoCliente, Cliente cliente) {
        Optional<Cliente> existingCliente = clienteRepository.findById(codigoCliente);
        if (existingCliente.isPresent()) {
            Cliente clienteToUpdate = existingCliente.get();
            clienteToUpdate.setNombre(cliente.getNombre());
            clienteToUpdate.setApellido(cliente.getApellido());
            clienteToUpdate.setCorreo(cliente.getCorreo());
            clienteToUpdate.setTelefono(cliente.getTelefono());
            return clienteRepository.save(clienteToUpdate);
        }
        return null;
    }

    @Override
    public void deleteCliente(Integer codigoCliente) {
        clienteRepository.deleteById(codigoCliente);
    }
}
