package com.lucascarvalho2508.bancotech.business.service;

import com.lucascarvalho2508.bancotech.controller.DTO.UsuarioResponse;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Usuario;
import com.lucascarvalho2508.bancotech.infrastructure.exception.UserNotFound;
import com.lucascarvalho2508.bancotech.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public Usuario buscarUsuarioPorId(long id) {
        Usuario user = usuarioRepository.findById(id)
                .orElseThrow(() -> new UserNotFound("Usuário não encontrado"));
        return user;
    }

    public List<UsuarioResponse> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(UsuarioResponse::from)
                .toList();
    }
}
