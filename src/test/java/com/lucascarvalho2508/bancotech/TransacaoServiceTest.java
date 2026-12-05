package com.lucascarvalho2508.bancotech;

import com.lucascarvalho2508.bancotech.business.service.AutorizacaoService;
import com.lucascarvalho2508.bancotech.business.service.NotificacaoService;
import com.lucascarvalho2508.bancotech.business.service.TransacaoService;
import com.lucascarvalho2508.bancotech.controller.DTO.TransacaoRequest;
import com.lucascarvalho2508.bancotech.controller.DTO.TransacaoResponse;
import com.lucascarvalho2508.bancotech.infrastructure.repository.CarteiraRepository;
import com.lucascarvalho2508.bancotech.infrastructure.repository.UsuarioRepository;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Carteira;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.TipoUsuario;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

@SpringBootTest
class TransacaoServiceTest {

    @Autowired
    private TransacaoService transacaoService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CarteiraRepository carteiraRepository;

    @MockitoBean
    private AutorizacaoService autorizacaoService;

    @MockitoBean
    private NotificacaoService notificacaoService;

    @Test
    void deveReverterTransferenciaQuandoNotificacaoFalhar() {
        Usuario pagador = criarUsuario("pagador@teste.com", "111", "100.00");
        Usuario recebedor = criarUsuario("recebedor@teste.com", "222", "50.00");

        when(autorizacaoService.validarTransferencia()).thenReturn(true);
        doThrow(new IllegalStateException("Falha na notificação"))
                .when(notificacaoService).enviarNotificacao();

        assertThrows(RuntimeException.class, () -> transacaoService.transferirValor(
                new TransacaoRequest(new BigDecimal("10.00"), pagador.getId(), recebedor.getId())));

        assertEquals(new BigDecimal("100.00"),
                carteiraRepository.findById(pagador.getCarteira().getId()).orElseThrow().getSaldo());
        assertEquals(new BigDecimal("50.00"),
                carteiraRepository.findById(recebedor.getCarteira().getId()).orElseThrow().getSaldo());
    }

    @Test
    void deveAtualizarOsSaldosERealizarTransferencia() {
        Usuario pagador = criarUsuario("pagador-sucesso@teste.com", "333", "100.00");
        Usuario recebedor = criarUsuario("recebedor-sucesso@teste.com", "444", "50.00");
        when(autorizacaoService.validarTransferencia()).thenReturn(true);

        TransacaoResponse resposta = transacaoService.transferirValor(
                new TransacaoRequest(new BigDecimal("10.00"), pagador.getId(), recebedor.getId()));

        assertEquals(new BigDecimal("10.00"), resposta.valor());
        assertEquals(pagador.getId(), resposta.pagadorId());
        assertEquals(recebedor.getId(), resposta.recebedorId());
        assertEquals(new BigDecimal("90.00"),
                carteiraRepository.findById(pagador.getCarteira().getId()).orElseThrow().getSaldo());
        assertEquals(new BigDecimal("60.00"),
                carteiraRepository.findById(recebedor.getCarteira().getId()).orElseThrow().getSaldo());
    }

    @Test
    void deveRejeitarTransferenciaComSaldoInsuficiente() {
        Usuario pagador = criarUsuario("pagador-sem-saldo@teste.com", "555", "5.00");
        Usuario recebedor = criarUsuario("recebedor-sem-saldo@teste.com", "666", "50.00");

        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class,
                () -> transacaoService.transferirValor(
                        new TransacaoRequest(new BigDecimal("10.00"),
                                pagador.getId(), recebedor.getId())));

        assertEquals("Saldo insuficiente para realizar a transação", excecao.getMessage());
    }

    private Usuario criarUsuario(String email, String cpfCnpj, String saldo) {
        Usuario usuario = new Usuario();
        usuario.setNomeCompleto(email);
        usuario.setEmail(email);
        usuario.setCpfCnpj(cpfCnpj);
        usuario.setSenha("senha");
        usuario.setTipoUsuario(TipoUsuario.COMUN);

        Carteira carteira = new Carteira();
        carteira.setSaldo(new BigDecimal(saldo));
        carteira.setUsuario(usuario);
        usuario.setCarteira(carteira);

        return usuarioRepository.saveAndFlush(usuario);
    }
}
