package com.lucascarvalho2508.bancotech.service.useCase;

import com.lucascarvalho2508.bancotech.model.Conta;
import com.lucascarvalho2508.bancotech.persistence.entity.ContaEntity;
import com.lucascarvalho2508.bancotech.persistence.entity.CorrenteEntity;
import com.lucascarvalho2508.bancotech.persistence.entity.PoupancaEntity;
import com.lucascarvalho2508.bancotech.persistence.repository.ContaRepository;
import com.lucascarvalho2508.bancotech.resource.dto.ContaReqDTO;
import com.lucascarvalho2508.bancotech.service.mapper.ContaMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Service
public class CriarContaUseCase {

    private final ContaRepository repository;
    private final ContaMapper mapper;
    private final Random random = new Random();

    public CriarContaUseCase(ContaRepository repository, ContaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public Conta execute(ContaReqDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Os dados da conta não podem ser nulos.");
        }

        String numeroConta = gerarNumeroContaUnico();

        ContaEntity entity;
        if ("POUPANCA".equalsIgnoreCase(dto.getTipoConta())) {
            entity = new PoupancaEntity(null, dto.getAgencia(), numeroConta, dto.getSaldo());
        } else if ("CORRENTE".equalsIgnoreCase(dto.getTipoConta())) {
            entity = new CorrenteEntity(null, dto.getAgencia(), numeroConta, dto.getSaldo());
        } else {
            throw new IllegalArgumentException("Tipo de conta inválido: " + dto.getTipoConta());
        }

        ContaEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    private String gerarNumeroContaUnico() {
        String numeroConta;
        do {
            int numero = random.nextInt(90000) + 10000; // 5 dígitos
            int digito = random.nextInt(10); // 1 dígito
            numeroConta = String.format("%05d-%d", numero, digito);
        } while (repository.findByNumeroConta(numeroConta).isPresent());
        return numeroConta;
    }
}
