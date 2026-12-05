package com.lucasCarvalho2508.bancoTech;

import com.jayway.jsonpath.JsonPath;
import com.lucascarvalho2508.bancotech.business.service.AutorizacaoService;
import com.lucascarvalho2508.bancotech.business.service.NotificacaoService;
import com.lucascarvalho2508.bancotech.infrastructure.repository.UsuarioRepository;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Carteira;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.TipoUsuario;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TransacaoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @MockitoBean
    private AutorizacaoService autorizacaoService;

    @MockitoBean
    private NotificacaoService notificacaoService;

    @Test
    void deveCriarEConsultarTransacao() throws Exception {
        Usuario pagador = criarUsuario("pagador-controller@teste.com", "333");
        Usuario recebedor = criarUsuario("recebedor-controller@teste.com", "444");
        when(autorizacaoService.validarTransferencia()).thenReturn(true);

        MvcResult resultado = mockMvc.perform(post("/transacoes")
                        .contentType("application/json")
                        .content("""
                                {
                                  "valor": 10.00,
                                  "peyer": %d,
                                  "payee": %d
                                }
                                """.formatted(pagador.getId(), recebedor.getId())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.valor").value(10.00))
                .andReturn();

        Number transacaoId = JsonPath.read(resultado.getResponse().getContentAsString(), "$.id");

        mockMvc.perform(get("/transacoes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));

        mockMvc.perform(get("/transacoes/{id}", transacaoId.longValue()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(transacaoId.longValue()))
                .andExpect(jsonPath("$.pagadorId").value(pagador.getId()))
                .andExpect(jsonPath("$.recebedorId").value(recebedor.getId()));
    }

    private Usuario criarUsuario(String email, String cpfCnpj) {
        Usuario usuario = new Usuario();
        usuario.setNomeCompleto(email);
        usuario.setEmail(email);
        usuario.setCpfCnpj(cpfCnpj);
        usuario.setSenha("senha");
        usuario.setTipoUsuario(TipoUsuario.COMUN);

        Carteira carteira = new Carteira();
        carteira.setSaldo(new BigDecimal("100.00"));
        carteira.setUsuario(usuario);
        usuario.setCarteira(carteira);

        return usuarioRepository.saveAndFlush(usuario);
    }
}
