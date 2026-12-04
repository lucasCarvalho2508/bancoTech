package com.lucascarvalho2508.bancotech.business.service;

import com.lucascarvalho2508.bancotech.controller.DTO.TransacaoRequest;
import com.lucascarvalho2508.bancotech.infrastructure.entity.TipoUsuario;
import com.lucascarvalho2508.bancotech.infrastructure.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TransacaoService {

    private final UsuarioService usuarioService;

    public void transferirValor(TransacaoRequest transacaoRequest) {

        var idPagador = transacaoRequest.peyer();
        var idRecebedor = transacaoRequest.payee();

        Usuario usuarioPagador = usuarioService.buscarUsuarioPorId(idPagador);
        Usuario usuarioRecebedor = usuarioService.buscarUsuarioPorId(idRecebedor);


        validarPagadorLojista(usuarioPagador);
        validarSaldoSuficiente(usuarioPagador, transacaoRequest.valor());


    }

    private void validarPagadorLojista(Usuario usuario) {
        try {
            if (usuario.getTipoUsuario().equals(TipoUsuario.LOJISTA)) {
                throw new IllegalArgumentException("Transações não podem ser realizadas por lojistas");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void validarSaldoSuficiente(Usuario usuario, BigDecimal valor) {
        try {
            if (usuario.getCarteira().getSaldo().compareTo(valor) < 0) {
                throw new IllegalArgumentException("Saldo insuficiente para realizar a transação");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
