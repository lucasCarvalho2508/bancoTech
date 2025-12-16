package com.lucascarvalho2508.bancotech.model.shared;

import java.util.Objects;
import java.util.regex.Pattern;

public class Agencia {
    private static final Pattern AGENCIA_FORMAT = Pattern.compile("^\\d{3}-\\d$");
    private final String value;

    public Agencia(String value) {
        if (value == null || !AGENCIA_FORMAT.matcher(value).matches()) {
            throw new IllegalArgumentException("Formato de agência inválido. Use o formato 000-0.");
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
        Agencia agencia = (Agencia) o;
        return Objects.equals(value, agencia.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
