package com.lucascarvalho2508.bancotech.controller.DTO;

import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Carteira;

import java.math.BigDecimal;

public record CarteiraResponse(Long id,
                               BigDecimal saldo) {

    public static CarteiraResponse from(Carteira carteira) {
        if (carteira == null) {
            return null;
        }

        return new CarteiraResponse(carteira.getId(), carteira.getSaldo());
    }
}
