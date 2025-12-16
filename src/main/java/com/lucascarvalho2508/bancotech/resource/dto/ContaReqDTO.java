package com.lucascarvalho2508.bancotech.resource.dto;

import java.math.BigDecimal;

public class ContaReqDTO {

    private String agencia;
    private BigDecimal saldo;
    private String tipoConta; // "CORRENTE" ou "POUPANCA"

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }
}
