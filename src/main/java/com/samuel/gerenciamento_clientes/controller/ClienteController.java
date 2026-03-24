package com.samuel.gerenciamento_clientes.controller;

import com.samuel.gerenciamento_clientes.entity.ClienteEntity;
import com.samuel.gerenciamento_clientes.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path="/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ResponseEntity<ClienteEntity> save(@RequestBody ClienteEntity novoCliente) {
        ClienteEntity cliente = clienteService.save(novoCliente);
        return ResponseEntity.status(201).build();
    }

    @GetMapping
    public ResponseEntity<List<ClienteEntity>> findAll() {
        List<ClienteEntity> clienteList = clienteService.findAll();
        return clienteList.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok().body(clienteList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteEntity> findById(@PathVariable Long id) {
        Optional<ClienteEntity> cliente = clienteService.findById(id);

        return cliente.isPresent()
            ? ResponseEntity.ok().body(cliente.get())
            : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        clienteService.deleteById(id);
        return ResponseEntity.status(204).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteEntity> atualizar(@PathVariable Long id, @RequestBody ClienteEntity atualizarCliente) {
        ClienteEntity entity = clienteService.atualizar(id, atualizarCliente);
        return ResponseEntity.ok(entity);
    }
}
