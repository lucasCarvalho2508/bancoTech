package com.lucascarvalho2508.bancotech.service.useCase;

import com.lucascarvalho2508.bancotech.persistence.repository.ContaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeletarContaUseCase {

    private final ContaRepository repository;

    public DeletarContaUseCase(ContaRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(UUID id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Conta não encontrada com o ID: " + id);
        }
        repository.deleteById(id);
    }
}
