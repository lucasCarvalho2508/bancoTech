package com.lucascarvalho2508.bancotech.infrastructure.client;

import com.lucascarvalho2508.bancotech.infrastructure.client.dto.AutorizacaoSTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(
		name = "autorizacao",
		url = "https://util.devi.tools/api/v2/authorize"
)
public interface AutorizacaoClient {

	@GetMapping
    public AutorizacaoSTO validarAutorizacao();
}
