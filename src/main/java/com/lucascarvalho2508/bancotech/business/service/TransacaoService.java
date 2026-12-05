package com.lucascarvalho2508.bancotech.business.service;

import com.lucascarvalho2508.bancotech.controller.DTO.TransacaoRequest;
import com.lucascarvalho2508.bancotech.controller.DTO.TransacaoResponse;
import com.lucascarvalho2508.bancotech.infrastructure.repository.TransacaoRepository;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.TipoUsuario;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Transacoes;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransacaoService {

    private final UsuarioService usuarioService;
    private final CarteiraService carteiraService;
    private final AutorizacaoService autorizacaoService;
    private final NotificacaoService notificacaoService;
    private final TransacaoRepository transacaoRepository;

    @Transactional(rollbackFor = Exception.class)
    public TransacaoResponse transferirValor(TransacaoRequest transacaoRequest) {

        var idPagador = transacaoRequest.peyer();
        var idRecebedor = transacaoRequest.payee();

        Usuario usuarioPagador = usuarioService.buscarUsuarioPorId(idPagador);
        Usuario usuarioRecebedor = usuarioService.buscarUsuarioPorId(idRecebedor);

        validarValorPositivo(transacaoRequest.valor());
        validarPagadorLojista(usuarioPagador);
        validarSaldoSuficiente(usuarioPagador, transacaoRequest.valor());
        validarTransferencia();

        try {
            carteiraService.atualizarSaldo(usuarioPagador.getCarteira().getId(), usuarioPagador.getCarteira().getSaldo().subtract(transacaoRequest.valor()));
            carteiraService.atualizarSaldo(usuarioRecebedor.getCarteira().getId(), usuarioRecebedor.getCarteira().getSaldo().add(transacaoRequest.valor()));
            notificacaoService.enviarNotificacao();

            Transacoes transacao = new Transacoes();
            transacao.setValor(transacaoRequest.valor());
            transacao.setPagador(usuarioPagador);
            transacao.setRecebedor(usuarioRecebedor);
            return TransacaoResponse.from(transacaoRepository.save(transacao));
        } catch (Exception e) {
            throw new RuntimeException("Erro ao realizar transferência", e);
        }
    }

    @Transactional(readOnly = true)
    public List<TransacaoResponse> listarTransacoes() {
        return transacaoRepository.findAll().stream()
                .map(TransacaoResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public TransacaoResponse buscarTransacaoPorId(Long id) {
        return transacaoRepository.findById(id)
                .map(TransacaoResponse::from)
                .orElseThrow(() -> new java.util.NoSuchElementException(
                        "Transação não encontrada com o ID: " + id));
    }

    private void validarValorPositivo(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor da transação deve ser maior que zero");
        }
    }

    private void validarTransferencia() {
        if (!autorizacaoService.validarTransferencia()) {
            throw new IllegalArgumentException("Transação não autorizada pela API de autorização");
        }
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
