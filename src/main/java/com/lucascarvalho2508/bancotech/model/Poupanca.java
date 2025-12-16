package com.lucascarvalho2508.bancotech.model;

import com.lucascarvalho2508.bancotech.model.shared.AccountId;
import com.lucascarvalho2508.bancotech.model.shared.Agencia;
import com.lucascarvalho2508.bancotech.model.shared.NumeroConta;
import com.lucascarvalho2508.bancotech.model.shared.Saldo;
import java.math.BigDecimal;

public class Poupanca extends Conta {

    private static final BigDecimal TAXA_RENDIMENTO = new BigDecimal("0.005");

    public Poupanca(AccountId id, Agencia agencia, NumeroConta numeroConta, Saldo saldo) {
        super(id, agencia, numeroConta, saldo);
    }

    @Override
    public BigDecimal calcularJuros() {
        if (getSaldo() == null) {
            return BigDecimal.ZERO;
        }
        return getSaldo().getValue().multiply(TAXA_RENDIMENTO);
    }
}
