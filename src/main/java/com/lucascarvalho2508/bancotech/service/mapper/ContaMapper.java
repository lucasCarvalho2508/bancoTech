package com.lucascarvalho2508.bancotech.service.mapper;

import com.lucascarvalho2508.bancotech.model.Conta;
import com.lucascarvalho2508.bancotech.model.Corrente;
import com.lucascarvalho2508.bancotech.model.Poupanca;
import com.lucascarvalho2508.bancotech.model.shared.AccountId;
import com.lucascarvalho2508.bancotech.model.shared.Agencia;
import com.lucascarvalho2508.bancotech.model.shared.NumeroConta;
import com.lucascarvalho2508.bancotech.model.shared.Saldo;
import com.lucascarvalho2508.bancotech.persistence.entity.ContaEntity;
import com.lucascarvalho2508.bancotech.persistence.entity.CorrenteEntity;
import com.lucascarvalho2508.bancotech.persistence.entity.PoupancaEntity;
import com.lucascarvalho2508.bancotech.resource.dto.ContaRespDTO;
import org.springframework.stereotype.Component;

@Component
public class ContaMapper {

    public ContaEntity toEntity(Conta domain) {
        if (domain == null) {
            return null;
        }

        if (domain instanceof Poupanca) {
            return new PoupancaEntity(
                    domain.getId().getValue(),
                    domain.getAgencia().getValue(),
                    domain.getNumeroConta().getValue(),
                    domain.getSaldo().getValue()
            );
        } else if (domain instanceof Corrente) {
            return new CorrenteEntity(
                    domain.getId().getValue(),
                    domain.getAgencia().getValue(),
                    domain.getNumeroConta().getValue(),
                    domain.getSaldo().getValue()
            );
        } else {
            throw new IllegalArgumentException("Tipo de conta desconhecido: " + domain.getClass().getName());
        }
    }

    public Conta toDomain(ContaEntity entity) {
        if (entity == null) {
            return null;
        }

        AccountId id = new AccountId(entity.getId());
        Agencia agencia = new Agencia(entity.getAgencia());
        NumeroConta numeroConta = new NumeroConta(entity.getNumeroConta());
        Saldo saldo = new Saldo(entity.getSaldo());

        if (entity instanceof PoupancaEntity) {
            return new Poupanca(id, agencia, numeroConta, saldo);
        } else if (entity instanceof CorrenteEntity) {
            return new Corrente(id, agencia, numeroConta, saldo);
        } else {
            throw new IllegalArgumentException("Tipo de entidade desconhecido: " + entity.getClass().getName());
        }
    }

    public ContaRespDTO toDTO(Conta domain) {
        if (domain == null) {
            return null;
        }

        ContaRespDTO dto = new ContaRespDTO();
        dto.setId(domain.getId().getValue());
        dto.setAgencia(domain.getAgencia().getValue());
        dto.setNumeroConta(domain.getNumeroConta().getValue());
        dto.setSaldo(domain.getSaldo().getValue());

        if (domain instanceof Poupanca) {
            dto.setTipoConta("POUPANCA");
        } else if (domain instanceof Corrente) {
            dto.setTipoConta("CORRENTE");
        }

        return dto;
    }
}
