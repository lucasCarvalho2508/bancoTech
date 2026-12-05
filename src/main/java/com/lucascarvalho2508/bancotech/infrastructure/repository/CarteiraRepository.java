package com.lucascarvalho2508.bancotech.infrastructure.repository;

import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Carteira;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarteiraRepository extends JpaRepository<Carteira, Long> {
}
