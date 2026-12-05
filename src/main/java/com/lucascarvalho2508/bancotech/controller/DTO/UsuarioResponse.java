package com.lucascarvalho2508.bancotech.controller.DTO;

import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.TipoUsuario;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Usuario;

public record UsuarioResponse(Long id,
                              String nomeCompleto,
                              String email,
                              String cpfCnpj,
                              TipoUsuario tipoUsuario,
                              CarteiraResponse carteira) {

    public static UsuarioResponse from(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNomeCompleto(),
                usuario.getEmail(),
                usuario.getCpfCnpj(),
                usuario.getTipoUsuario(),
                CarteiraResponse.from(usuario.getCarteira()));
    }
}
