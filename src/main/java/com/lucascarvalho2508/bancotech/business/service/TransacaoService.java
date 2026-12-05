package com.lucascarvalho2508.bancotech.business.service;

import com.lucascarvalho2508.bancotech.business.event.TransacaoRealizadaEvent;
import com.lucascarvalho2508.bancotech.controller.DTO.TransacaoRequest;
import com.lucascarvalho2508.bancotech.controller.DTO.TransacaoResponse;
import com.lucascarvalho2508.bancotech.infrastructure.repository.TransacaoRepository;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.TipoUsuario;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Transacoes;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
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
    private final ApplicationEventPublisher eventPublisher;

    @Transactional(rollbackFor = Exception.class)
    public TransacaoResponse transferirValor(TransacaoRequest transacaoRequest) {
        Usuario pagador = buscarUsuario(transacaoRequest.peyer());
        Usuario recebedor = buscarUsuario(transacaoRequest.payee());

        validarTransacao(pagador, recebedor, transacaoRequest.valor());
        atualizarSaldos(pagador, recebedor, transacaoRequest.valor());

        // A notificacao faz parte da operacao e pode gerar rollback em caso de falha.
        notificacaoService.enviarNotificacao();

        Transacoes transacaoSalva = registrarTransacao(pagador, recebedor, transacaoRequest.valor());
        publicarEvento(transacaoSalva);

        return TransacaoResponse.from(transacaoSalva);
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

    // Busca as duas partes antes de iniciar os calculos da transferencia.
    private Usuario buscarUsuario(long usuarioId) {
        return usuarioService.buscarUsuarioPorId(usuarioId);
    }

    // Centraliza todas as regras necessarias para autorizar a transferencia.
    private void validarTransacao(Usuario pagador, Usuario recebedor, BigDecimal valor) {
        validarValorPositivo(valor);
        validarPagadorLojista(pagador);
        validarSaldoSuficiente(pagador, valor);
        validarTransferencia();
    }

    // Atualiza as carteiras usando o novo saldo calculado em cada responsavel.
    private void atualizarSaldos(Usuario pagador, Usuario recebedor, BigDecimal valor) {
        BigDecimal novoSaldoPagador = pagador.getCarteira().getSaldo().subtract(valor);
        BigDecimal novoSaldoRecebedor = recebedor.getCarteira().getSaldo().add(valor);

        carteiraService.atualizarSaldo(pagador.getCarteira().getId(), novoSaldoPagador);
        carteiraService.atualizarSaldo(recebedor.getCarteira().getId(), novoSaldoRecebedor);
    }

    // Persiste o registro historico somente apos o saldo ser atualizado.
    private Transacoes registrarTransacao(Usuario pagador, Usuario recebedor, BigDecimal valor) {
        Transacoes transacao = new Transacoes();
        transacao.setValor(valor);
        transacao.setPagador(pagador);
        transacao.setRecebedor(recebedor);
        return transacaoRepository.save(transacao);
    }

    // Notifica os demais componentes que uma transacao foi concluida.
    private void publicarEvento(Transacoes transacao) {
        eventPublisher.publishEvent(new TransacaoRealizadaEvent(transacao.getId()));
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
        if (TipoUsuario.LOJISTA.equals(usuario.getTipoUsuario())) {
            throw new IllegalArgumentException("Transações não podem ser realizadas por lojistas");
        }
    }

    private void validarSaldoSuficiente(Usuario usuario, BigDecimal valor) {
        if (usuario.getCarteira().getSaldo().compareTo(valor) < 0) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar a transação");
        }
    }

}
