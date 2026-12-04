package com.lucascarvalho2508.bancotech.controller.DTO;

import java.math.BigDecimal;

public record TransacaoRequest(BigDecimal valor,
                               long peyer,
                               long payee) {
}
