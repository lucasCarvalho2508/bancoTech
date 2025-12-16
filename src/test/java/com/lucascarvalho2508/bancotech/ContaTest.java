package com.lucascarvalho2508.bancotech;

import com.lucascarvalho2508.bancotech.model.Corrente;
import com.lucascarvalho2508.bancotech.model.Poupanca;
import com.lucascarvalho2508.bancotech.model.shared.AccountId;
import com.lucascarvalho2508.bancotech.model.shared.Agencia;
import com.lucascarvalho2508.bancotech.model.shared.NumeroConta;
import com.lucascarvalho2508.bancotech.model.shared.Saldo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class ContaTest {

    private AccountId accountId;
    private Agencia agencia;
    private NumeroConta numeroConta;

    @BeforeEach
    void setUp() {
        accountId = new AccountId(UUID.randomUUID());
        agencia = new Agencia("001-1");
        numeroConta = new NumeroConta("11111-1");
    }

    @Test
    void deveDepositarValorPositivoCorretamente() {
        Saldo saldoInicial = new Saldo(new BigDecimal("100.00"));
        Corrente conta = new Corrente(accountId, agencia, numeroConta, saldoInicial);

        conta.depositar(new BigDecimal("50.00"));

        assertEquals(new BigDecimal("150.00"), conta.getSaldo().getValue());
    }

    @Test
    void naoDeveDepositarValorNulo() {
        Saldo saldoInicial = new Saldo(new BigDecimal("100.00"));
        Poupanca conta = new Poupanca(accountId, agencia, numeroConta, saldoInicial);

        assertThrows(IllegalArgumentException.class, () -> conta.depositar(null));
    }

    @Test
    void naoDeveDepositarValorNegativoOuZero() {
        Saldo saldoInicial = new Saldo(new BigDecimal("100.00"));
        Corrente conta = new Corrente(accountId, agencia, numeroConta, saldoInicial);

        assertThrows(IllegalArgumentException.class, () -> conta.depositar(new BigDecimal("-10.00")));
        assertThrows(IllegalArgumentException.class, () -> conta.depositar(BigDecimal.ZERO));
    }
}
