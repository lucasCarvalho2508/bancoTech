package com.lucascarvalho2508.bancotech.service.useCase;

import com.lucascarvalho2508.bancotech.model.Conta;
import com.lucascarvalho2508.bancotech.model.Poupanca;
import com.lucascarvalho2508.bancotech.model.shared.AccountId;
import com.lucascarvalho2508.bancotech.model.shared.Agencia;
import com.lucascarvalho2508.bancotech.model.shared.NumeroConta;
import com.lucascarvalho2508.bancotech.model.shared.Saldo;
import com.lucascarvalho2508.bancotech.persistence.entity.PoupancaEntity;
import com.lucascarvalho2508.bancotech.persistence.repository.ContaRepository;
import com.lucascarvalho2508.bancotech.service.mapper.ContaMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BuscarContaPorIdUseCaseTest {

    @Mock
    private ContaRepository repository;

    @Mock
    private ContaMapper mapper;

    @InjectMocks
    private BuscarContaPorIdUseCase useCase;

    private UUID id;
    private PoupancaEntity contaEntity;
    private Poupanca contaDomain;

    @BeforeEach
    void setUp() {
        id = UUID.randomUUID();
        contaEntity = new PoupancaEntity(id, "001-1", "12345-6", BigDecimal.TEN);
        contaDomain = new Poupanca(
                new AccountId(id),
                new Agencia("001-1"),
                new NumeroConta("12345-6"),
                new Saldo(BigDecimal.TEN)
        );
    }

    @Test
    void deveRetornarContaQuandoEncontrada() {
        // Arrange
        when(repository.findById(id)).thenReturn(Optional.of(contaEntity));
        when(mapper.toDomain(contaEntity)).thenReturn(contaDomain);

        // Act
        Optional<Conta> resultado = useCase.execute(id);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals(contaDomain, resultado.get());
        assertEquals(id, resultado.get().getId().getValue());
        assertTrue(resultado.get() instanceof Poupanca);

        verify(repository).findById(id);
        verify(mapper).toDomain(contaEntity);
        verify(mapper, never()).toDTO(any());
    }

    @Test
    void deveRetornarVazioQuandoContaNaoEncontrada() {
        // Arrange
        when(repository.findById(id)).thenReturn(Optional.empty());

        // Act
        Optional<Conta> resultado = useCase.execute(id);

        // Assert
        assertFalse(resultado.isPresent());
        verify(repository).findById(id);
        verify(mapper, never()).toDomain(any());
        verify(mapper, never()).toDTO(any());
    }
}
