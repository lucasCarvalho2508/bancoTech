package com.lucascarvalho2508.bancotech.model;

import com.lucascarvalho2508.bancotech.model.shared.AccountId;
import com.lucascarvalho2508.bancotech.model.shared.Agencia;
import com.lucascarvalho2508.bancotech.model.shared.NumeroConta;
import com.lucascarvalho2508.bancotech.model.shared.Saldo;
import java.math.BigDecimal;
import java.util.Objects;

public abstract class Conta {

    private AccountId id;
    private Agencia agencia;
    private NumeroConta numeroConta;
    private Saldo saldo;

    // Construtor para garantir que a conta seja criada em um estado válido
    protected Conta(AccountId id, Agencia agencia, NumeroConta numeroConta, Saldo saldo) {
        this.id = id;
        this.agencia = agencia;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    // Getters públicos
    public AccountId getId() {
        return id;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public NumeroConta getNumeroConta() {
        return numeroConta;
    }

    public Saldo getSaldo() {
        return saldo;
    }

    // Método de negócio para alterar o estado (exemplo)
    public void depositar(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor do depósito deve ser positivo.");
        }
        this.saldo = new Saldo(this.saldo.getValue().add(valor));
    }

    public abstract BigDecimal calcularJuros();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Conta conta = (Conta) o;
        return Objects.equals(id, conta.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
