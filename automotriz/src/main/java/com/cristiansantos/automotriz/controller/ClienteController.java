package com.cristiansantos.automotriz.controller;

import com.cristiansantos.automotriz.model.Cliente;
import com.cristiansantos.automotriz.service.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> getAllClientes() {
        return clienteService.getAllClientes();
    }

    @GetMapping("/{codigoCliente}")
    public ResponseEntity<Cliente> getClienteByCodigo(@PathVariable Integer codigoCliente) {
        Optional<Cliente> cliente = clienteService.getClienteByCodigo(codigoCliente);
        return cliente.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<String> createCliente(@RequestBody Cliente cliente) {
        Cliente savedCliente = clienteService.saveCliente(cliente);
        if (savedCliente == null) {
            return new ResponseEntity<>("El correo ya existe", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>("Cliente creado correctamente", HttpStatus.CREATED);
    }

    @PutMapping("/{codigoCliente}")
    public ResponseEntity<String> updateCliente(@PathVariable Integer codigoCliente, @RequestBody Cliente cliente) {
        Cliente updatedCliente = clienteService.updateCliente(codigoCliente, cliente);
        if (updatedCliente != null) {
            return ResponseEntity.ok("Cliente con ID " + codigoCliente + " se actualizo");
        }
        return new ResponseEntity<>("El cliente no existe", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{codigoCliente}")
    public ResponseEntity<String> deleteCliente(@PathVariable Integer codigoCliente) {
        clienteService.deleteCliente(codigoCliente);
        return ResponseEntity.ok("Cliente con ID " + codigoCliente + " se elimino correctamente");
    }
}
