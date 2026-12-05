package com.lucascarvalho2508.bancotech;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listaUsuariosComunsELojistasSemExporSenha() throws Exception {
        mockMvc.perform(get("/usuarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].tipoUsuario")
                        .value(containsInAnyOrder("COMUN", "LOJISTA")))
                .andExpect(jsonPath("$[0].id").exists())
                .andExpect(jsonPath("$[0].nomeCompleto").exists())
                .andExpect(jsonPath("$[0].email").exists())
                .andExpect(jsonPath("$[0].cpfCnpj").exists())
                .andExpect(jsonPath("$[0].carteira.id").exists())
                .andExpect(jsonPath("$[0].carteira.saldo").exists())
                .andExpect(jsonPath("$[0].senha").doesNotExist());
    }
}
