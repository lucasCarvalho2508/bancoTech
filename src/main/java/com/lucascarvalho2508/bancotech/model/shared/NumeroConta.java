package com.lucascarvalho2508.bancotech.model.shared;

import java.util.Objects;
import java.util.regex.Pattern;

public class NumeroConta {
    private static final Pattern NUMERO_CONTA_FORMAT = Pattern.compile("^\\d{5}-\\d$");
    private final String value;

    public NumeroConta(String value) {
        if (value == null || !NUMERO_CONTA_FORMAT.matcher(value).matches()) {
            throw new IllegalArgumentException("Formato de número de conta inválido. Use o formato xxxxx-x.");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public String getDigitoVerificador() {
        return value.substring(value.length() - 1);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NumeroConta that = (NumeroConta) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
