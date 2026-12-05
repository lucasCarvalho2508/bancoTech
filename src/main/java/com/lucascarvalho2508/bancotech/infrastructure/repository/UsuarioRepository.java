package com.lucascarvalho2508.bancotech.infrastructure.repository;

import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByEmail(String email);
    Usuario findByCpfCnpj(String cpfCnpj);
}
