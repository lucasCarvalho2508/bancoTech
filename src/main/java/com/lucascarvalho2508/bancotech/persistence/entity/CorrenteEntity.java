package com.lucascarvalho2508.bancotech.persistence.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@DiscriminatorValue("CORRENTE")
public class CorrenteEntity extends ContaEntity {

    public CorrenteEntity() {
        super();
    }

    public CorrenteEntity(UUID id, String agencia, String numeroConta, BigDecimal saldo) {
        super(id, agencia, numeroConta, saldo);
    }
}
