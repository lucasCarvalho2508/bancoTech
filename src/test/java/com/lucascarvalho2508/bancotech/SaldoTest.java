package com.lucascarvalho2508.bancotech;

import com.lucascarvalho2508.bancotech.model.shared.Saldo;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class SaldoTest {

    @Test
    void deveCriarSaldoComValorValido() {
        Saldo saldo = new Saldo(new BigDecimal("100.50"));
        assertEquals(new BigDecimal("100.50"), saldo.getValue());
    }

    @Test
    void deveCriarSaldoComValorZero() {
        Saldo saldo = new Saldo(BigDecimal.ZERO);
        assertEquals(BigDecimal.ZERO, saldo.getValue());
    }

    @Test
    void naoDeveCriarSaldoNulo() {
        assertThrows(IllegalArgumentException.class, () -> new Saldo(null));
    }

    @Test
    void naoDeveCriarSaldoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> new Saldo(new BigDecimal("-0.01")));
    }
}
