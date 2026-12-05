package com.lucascarvalho2508.bancotech.business.service;

import com.lucascarvalho2508.bancotech.infrastructure.client.AutorizacaoClient;
import com.lucascarvalho2508.bancotech.infrastructure.client.NotificacaoClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class NotificacaoService {

    private final NotificacaoClient client;

    public void enviarNotificacao() {
        client.enviarNotificacao();
    }


}
