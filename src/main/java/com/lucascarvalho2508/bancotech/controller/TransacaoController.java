package com.lucascarvalho2508.bancotech.controller;

import com.lucascarvalho2508.bancotech.business.service.TransacaoService;
import com.lucascarvalho2508.bancotech.controller.DTO.TransacaoRequest;
import com.lucascarvalho2508.bancotech.controller.DTO.TransacaoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/transacoes")
@RequiredArgsConstructor
public class TransacaoController {

    private final TransacaoService transacaoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransacaoResponse transferir(@RequestBody TransacaoRequest request) {
        return transacaoService.transferirValor(request);
    }

    @GetMapping
    public List<TransacaoResponse> listar() {
        return transacaoService.listarTransacoes();
    }

    @GetMapping("/{id}")
    public TransacaoResponse buscarPorId(@PathVariable Long id) {
        try {
            return transacaoService.buscarTransacaoPorId(id);
        } catch (NoSuchElementException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        }
    }
}
