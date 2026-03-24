package com.samuel.gerenciamento_clientes.repository;

import com.samuel.gerenciamento_clientes.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {
}
