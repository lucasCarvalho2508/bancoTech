package com.lucascarvalho2508.bancotech.infrastructure.repository;

import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Transacoes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacoes, Long> {
}
