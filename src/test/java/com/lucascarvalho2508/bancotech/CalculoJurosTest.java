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

class CalculoJurosTest {

    private AccountId accountId;
    private Agencia agencia;
    private NumeroConta numeroConta;

    @BeforeEach
    void setUp() {
        accountId = new AccountId(UUID.randomUUID());
        agencia = new Agencia("002-2");
        numeroConta = new NumeroConta("22222-2");
    }

    @Test
    void deveCalcularJurosCorretamenteParaContaPoupanca() {
        Saldo saldo = new Saldo(new BigDecimal("1000.00"));
        Poupanca poupanca = new Poupanca(accountId, agencia, numeroConta, saldo);

        BigDecimal juros = poupanca.calcularJuros(); // 1000 * 0.005

        assertEquals(0, new BigDecimal("5.00").compareTo(juros));
    }

    @Test
    void deveCalcularJurosCorretamenteParaContaCorrente() {
        Saldo saldo = new Saldo(new BigDecimal("1000.00"));
        Corrente corrente = new Corrente(accountId, agencia, numeroConta, saldo);

        BigDecimal juros = corrente.calcularJuros(); // 1000 * 0.0796

        assertEquals(0, new BigDecimal("79.60").compareTo(juros));
    }
}
