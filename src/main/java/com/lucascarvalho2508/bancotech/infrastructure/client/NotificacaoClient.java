package com.lucascarvalho2508.bancotech.infrastructure.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(
        url = "https://util.devi.tools/api/v1/notify",
        name = "notificacao"
)
public interface NotificacaoClient {

    @PostMapping
    void enviarNotificacao();
}
