package com.lucascarvalho2508.bancotech.controller.DTO;

import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Transacoes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoResponse(Long id,
                                BigDecimal valor,
                                Long pagadorId,
                                Long recebedorId,
                                LocalDateTime dataHoraTransacao) {

    public static TransacaoResponse from(Transacoes transacao) {
        return new TransacaoResponse(
                transacao.getId(),
                transacao.getValor(),
                transacao.getPagador().getId(),
                transacao.getRecebedor().getId(),
                transacao.getDataHoraTransacao());
    }
}
