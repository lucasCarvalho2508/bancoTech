package com.lucascarvalho2508.bancotech;

import com.lucascarvalho2508.bancotech.model.shared.Agencia;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AgenciaTest {

    @Test
    void deveCriarAgenciaComFormatoValido() {
        Agencia agencia = new Agencia("123-4");
        assertEquals("123-4", agencia.getValue());
    }

    @Test
    void naoDeveCriarAgenciaComFormatoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new Agencia("1234"));
        assertThrows(IllegalArgumentException.class, () -> new Agencia("12-34"));
        assertThrows(IllegalArgumentException.class, () -> new Agencia("abc-d"));
    }

    @Test
    void naoDeveCriarAgenciaNula() {
        assertThrows(IllegalArgumentException.class, () -> new Agencia(null));
    }

    @Test
    void deveRetornarDigitoVerificadorCorretamente() {
        Agencia agencia = new Agencia("987-6");
        assertEquals("6", agencia.getDigitoVerificador());
    }
}
