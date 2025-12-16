package com.lucascarvalho2508.bancotech.resource.controller;

import com.lucascarvalho2508.bancotech.model.Conta;
import com.lucascarvalho2508.bancotech.resource.dto.ContaReqDTO;
import com.lucascarvalho2508.bancotech.resource.dto.ContaRespDTO;
import com.lucascarvalho2508.bancotech.service.mapper.ContaMapper;
import com.lucascarvalho2508.bancotech.service.useCase.AtualizarContaUseCase;
import com.lucascarvalho2508.bancotech.service.useCase.BuscarContaPorIdUseCase;
import com.lucascarvalho2508.bancotech.service.useCase.CriarContaUseCase;
import com.lucascarvalho2508.bancotech.service.useCase.DeletarContaUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/contas")
public class ContaController {

    private final CriarContaUseCase criarContaUseCase;
    private final BuscarContaPorIdUseCase buscarContaPorIdUseCase;
    private final AtualizarContaUseCase atualizarContaUseCase;
    private final DeletarContaUseCase deletarContaUseCase;
    private final ContaMapper mapper;

    public ContaController(CriarContaUseCase criarContaUseCase,
                           BuscarContaPorIdUseCase buscarContaPorIdUseCase,
                           AtualizarContaUseCase atualizarContaUseCase,
                           DeletarContaUseCase deletarContaUseCase,
                           ContaMapper mapper) {
        this.criarContaUseCase = criarContaUseCase;
        this.buscarContaPorIdUseCase = buscarContaPorIdUseCase;
        this.atualizarContaUseCase = atualizarContaUseCase;
        this.deletarContaUseCase = deletarContaUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<ContaRespDTO> criar(@RequestBody ContaReqDTO dto) {
        Conta contaCriada = criarContaUseCase.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDTO(contaCriada));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContaRespDTO> buscarPorId(@PathVariable UUID id) {
        return buscarContaPorIdUseCase.execute(id)
                .map(mapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContaRespDTO> atualizar(@PathVariable UUID id, @RequestBody ContaReqDTO dto) {
        Conta contaAtualizada = buscarContaPorIdUseCase.execute(id)
                .map(contaExistente -> {
                    // Atualiza o saldo da conta existente com o valor do DTO
                    contaExistente.depositar(dto.getSaldo());
                    return contaExistente;
                })
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada com o ID: " + id));

        // Executa o caso de uso para atualizar a conta no banco de dados
        Conta contaSalva = atualizarContaUseCase.execute(id, contaAtualizada);

        return ResponseEntity.ok(mapper.toDTO(contaSalva));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        deletarContaUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
