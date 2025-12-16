package com.lucascarvalho2508.bancotech.persistence.repository;

import com.lucascarvalho2508.bancotech.persistence.entity.ContaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ContaRepository extends JpaRepository<ContaEntity, UUID> {

    Optional<ContaEntity> findByNumeroConta(String numeroConta);
}
