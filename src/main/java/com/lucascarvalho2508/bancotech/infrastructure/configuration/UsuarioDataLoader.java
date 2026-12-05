package com.lucascarvalho2508.bancotech.infrastructure.configuration;

import com.lucascarvalho2508.bancotech.infrastructure.repository.UsuarioRepository;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Carteira;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.TipoUsuario;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class UsuarioDataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) {
        criarUsuarioSeNaoExistir(
                "Usuário Comum de Exemplo",
                "comum@bancotech.local",
                "11111111111",
                TipoUsuario.COMUN);
        criarUsuarioSeNaoExistir(
                "Lojista de Exemplo",
                "lojista@bancotech.local",
                "00000000000191",
                TipoUsuario.LOJISTA);
    }

    private void criarUsuarioSeNaoExistir(String nome, String email, String documento, TipoUsuario tipo) {
        if (usuarioRepository.findByEmail(email) != null) {
            return;
        }

        Usuario usuario = new Usuario();
        usuario.setNomeCompleto(nome);
        usuario.setEmail(email);
        usuario.setCpfCnpj(documento);
        usuario.setTipoUsuario(tipo);

        Carteira carteira = new Carteira();
        carteira.setSaldo(BigDecimal.ZERO);
        carteira.setUsuario(usuario);
        usuario.setCarteira(carteira);

        usuarioRepository.save(usuario);
    }
}
