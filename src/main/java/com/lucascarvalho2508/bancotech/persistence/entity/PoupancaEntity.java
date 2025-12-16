package com.lucascarvalho2508.bancotech.persistence.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@DiscriminatorValue("POUPANCA")
public class PoupancaEntity extends ContaEntity {

    public PoupancaEntity() {
        super();
    }

    public PoupancaEntity(UUID id, String agencia, String numeroConta, BigDecimal saldo) {
        super(id, agencia, numeroConta, saldo);
    }
}
