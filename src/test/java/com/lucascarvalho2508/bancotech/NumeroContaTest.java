package com.lucascarvalho2508.bancotech;

import com.lucascarvalho2508.bancotech.model.shared.NumeroConta;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumeroContaTest {

    @Test
    void deveCriarNumeroContaComFormatoValido() {
        NumeroConta numeroConta = new NumeroConta("12345-6");
        assertEquals("12345-6", numeroConta.getValue());
    }

    @Test
    void naoDeveCriarNumeroContaComFormatoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new NumeroConta("123456"));
        assertThrows(IllegalArgumentException.class, () -> new NumeroConta("1234-56"));
        assertThrows(IllegalArgumentException.class, () -> new NumeroConta("abcde-f"));
    }

    @Test
    void naoDeveCriarNumeroContaNulo() {
        assertThrows(IllegalArgumentException.class, () -> new NumeroConta(null));
    }

    @Test
    void deveRetornarDigitoVerificadorCorretamente() {
        NumeroConta numeroConta = new NumeroConta("54321-0");
        assertEquals("0", numeroConta.getDigitoVerificador());
    }
}
