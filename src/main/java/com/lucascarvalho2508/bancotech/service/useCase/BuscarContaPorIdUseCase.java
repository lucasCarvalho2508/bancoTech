package com.lucascarvalho2508.bancotech.service.useCase;

import com.lucascarvalho2508.bancotech.model.Conta;
import com.lucascarvalho2508.bancotech.persistence.repository.ContaRepository;
import com.lucascarvalho2508.bancotech.service.mapper.ContaMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class BuscarContaPorIdUseCase {

    private final ContaRepository repository;
    private final ContaMapper mapper;

    public BuscarContaPorIdUseCase(ContaRepository repository, ContaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public Optional<Conta> execute(UUID id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }
}
