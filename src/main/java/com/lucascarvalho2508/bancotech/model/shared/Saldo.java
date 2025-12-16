package com.lucascarvalho2508.bancotech.model.shared;

import java.math.BigDecimal;
import java.util.Objects;

public class Saldo {
    private final BigDecimal value;

    public Saldo(BigDecimal value) {
        if (value == null || value.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O saldo não pode ser nulo ou negativo.");
        }
        this.value = value;
    }

    public BigDecimal getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Saldo saldo = (Saldo) o;
        return Objects.equals(value, saldo.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
