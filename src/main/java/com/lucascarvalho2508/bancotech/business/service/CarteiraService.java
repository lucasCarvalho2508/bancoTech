package com.lucascarvalho2508.bancotech.business.service;

import com.lucascarvalho2508.bancotech.infrastructure.repository.CarteiraRepository;
import com.lucascarvalho2508.bancotech.infrastructure.repository.entity.Carteira;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CarteiraService {

    private final CarteiraRepository repository;

    public void salvar(Carteira carteira) {
        repository.save(carteira);
    }

    public void atualizarSaldo(Long id, BigDecimal valor) {
        Carteira carteira = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Carteira não encontrada com o ID: " + id));

        carteira.setSaldo(valor);
        repository.save(carteira);

    }
}
