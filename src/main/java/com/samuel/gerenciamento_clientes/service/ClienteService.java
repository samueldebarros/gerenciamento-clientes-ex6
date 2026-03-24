package com.samuel.gerenciamento_clientes.service;

import com.samuel.gerenciamento_clientes.entity.ClienteEntity;
import com.samuel.gerenciamento_clientes.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public ClienteEntity save(ClienteEntity novoCliente) {
        return clienteRepository.save(novoCliente);
    }

    public List<ClienteEntity> findAll() {
        return clienteRepository.findAll();
    }

    public Optional<ClienteEntity> findById(Long id) {
        return clienteRepository.findById(id);
    }

    public void deleteById(Long id) {
        clienteRepository.deleteById(id);
    }

    public ClienteEntity atualizar(Long id, ClienteEntity atualizarCliente) {
        ClienteEntity entity = clienteRepository.findById(id).get();

        entity.setName(atualizarCliente.getName());
        entity.setEmail(atualizarCliente.getEmail());
        entity.setPhone(atualizarCliente.getPhone());

        return clienteRepository.save(entity);
    }
}
