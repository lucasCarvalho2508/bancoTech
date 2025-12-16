package com.lucascarvalho2508.bancotech.service.useCase;

import com.lucascarvalho2508.bancotech.model.Conta;
import com.lucascarvalho2508.bancotech.persistence.entity.ContaEntity;
import com.lucascarvalho2508.bancotech.persistence.repository.ContaRepository;
import com.lucascarvalho2508.bancotech.service.mapper.ContaMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AtualizarContaUseCase {

    private final ContaRepository repository;
    private final ContaMapper mapper;

    public AtualizarContaUseCase(ContaRepository repository, ContaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public Conta execute(UUID id, Conta contaAtualizada) {
        // Validação defensiva
        if (id == null || contaAtualizada == null) {
            throw new IllegalArgumentException("O ID e os dados da conta não podem ser nulos para atualização.");
        }

        // Validação de Consistência: O ID da URL deve ser o mesmo do corpo da requisição
        if (!id.equals(contaAtualizada.getId().getValue())) {
            throw new IllegalArgumentException("Conflito de IDs. O ID da URL não corresponde ao ID da conta.");
        }

        ContaEntity entityExistente = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada com o ID: " + id));

        // Validação de Imutabilidade: Garante que dados imutáveis não foram alterados
        if (!entityExistente.getAgencia().equals(contaAtualizada.getAgencia().getValue()) ||
            !entityExistente.getNumeroConta().equals(contaAtualizada.getNumeroConta().getValue())) {
            throw new IllegalArgumentException("A agência e o número da conta não podem ser alterados.");
        }

        // Atualiza apenas os campos permitidos (neste caso, o saldo)
        entityExistente.setSaldo(contaAtualizada.getSaldo().getValue());

        ContaEntity updatedEntity = repository.save(entityExistente);
        return mapper.toDomain(updatedEntity);
    }
}
