package com.lucascarvalho2508.bancotech.service.useCase;

import com.lucascarvalho2508.bancotech.model.Conta;
import com.lucascarvalho2508.bancotech.model.Corrente;
import com.lucascarvalho2508.bancotech.model.shared.AccountId;
import com.lucascarvalho2508.bancotech.model.shared.Agencia;
import com.lucascarvalho2508.bancotech.model.shared.NumeroConta;
import com.lucascarvalho2508.bancotech.model.shared.Saldo;
import com.lucascarvalho2508.bancotech.persistence.entity.ContaEntity;
import com.lucascarvalho2508.bancotech.persistence.entity.CorrenteEntity;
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
class AtualizarContaUseCaseTest {

    @Mock
    private ContaRepository repository;

    @Mock
    private ContaMapper mapper;

    @InjectMocks
    private AtualizarContaUseCase useCase;

    private Corrente contaAtualizadaDomain;
    private CorrenteEntity contaExistenteEntity;
    private UUID id;

    @BeforeEach
    void setUp() {
        id = UUID.randomUUID();
        contaExistenteEntity = new CorrenteEntity(
                id, "001-1", "11111-1", new BigDecimal("100.00")
        );
        
        contaAtualizadaDomain = new Corrente(
                new AccountId(id),
                new Agencia("001-1"),
                new NumeroConta("11111-1"),
                new Saldo(new BigDecimal("200.00"))
        );
    }

    @Test
    void deveAtualizarContaComSucesso() {
        // Arrange
        when(repository.findById(id)).thenReturn(Optional.of(contaExistenteEntity));
        when(repository.save(any(ContaEntity.class))).thenReturn(contaExistenteEntity);
        when(mapper.toDomain(contaExistenteEntity)).thenReturn(contaAtualizadaDomain);

        // Act
        Conta resultado = useCase.execute(id, contaAtualizadaDomain);

        // Assert
        assertNotNull(resultado);
        assertEquals(new BigDecimal("200.00"), resultado.getSaldo().getValue());
        verify(repository).save(contaExistenteEntity);
        assertEquals(new BigDecimal("200.00"), contaExistenteEntity.getSaldo()); // Verifica se o saldo foi atualizado na entidade
    }

    @Test
    void deveLancarErroQuandoContaNaoExiste() {
        // Arrange
        when(repository.findById(id)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(id, contaAtualizadaDomain));
        verify(repository, never()).save(any());
    }

    @Test
    void deveLancarErroQuandoIdUrlEDadosDivergem() {
        // Arrange
        UUID idDiferente = UUID.randomUUID();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(idDiferente, contaAtualizadaDomain));
        verify(repository, never()).save(any());
    }

    @Test
    void deveLancarErroAoTentarAlterarAgencia() {
        // Arrange
        Corrente contaComAgenciaDiferente = new Corrente(
                new AccountId(id),
                new Agencia("999-9"), // Agência diferente
                new NumeroConta("11111-1"),
                new Saldo(new BigDecimal("200.00"))
        );
        when(repository.findById(id)).thenReturn(Optional.of(contaExistenteEntity));

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(id, contaComAgenciaDiferente));
        verify(repository, never()).save(any());
    }
}
