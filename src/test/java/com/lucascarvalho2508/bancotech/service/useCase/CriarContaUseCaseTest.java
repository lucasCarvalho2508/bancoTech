package com.lucascarvalho2508.bancotech.service.useCase;

import com.lucascarvalho2508.bancotech.model.Conta;
import com.lucascarvalho2508.bancotech.model.Poupanca;
import com.lucascarvalho2508.bancotech.model.shared.AccountId;
import com.lucascarvalho2508.bancotech.model.shared.Agencia;
import com.lucascarvalho2508.bancotech.model.shared.NumeroConta;
import com.lucascarvalho2508.bancotech.model.shared.Saldo;
import com.lucascarvalho2508.bancotech.persistence.entity.ContaEntity;
import com.lucascarvalho2508.bancotech.persistence.entity.PoupancaEntity;
import com.lucascarvalho2508.bancotech.persistence.repository.ContaRepository;
import com.lucascarvalho2508.bancotech.resource.dto.ContaReqDTO;
import com.lucascarvalho2508.bancotech.service.mapper.ContaMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CriarContaUseCaseTest {

    @Mock
    private ContaRepository repository;

    @Mock
    private ContaMapper mapper;

    @InjectMocks
    private CriarContaUseCase useCase;

    private ContaReqDTO reqDTO;

    @BeforeEach
    void setUp() {
        reqDTO = new ContaReqDTO();
        reqDTO.setAgencia("001-1");
        reqDTO.setSaldo(new BigDecimal("100.00"));
        reqDTO.setTipoConta("POUPANCA");
    }

    @Test
    void deveCriarContaComSucesso() {
        // Arrange
        UUID generatedId = UUID.randomUUID();
        
        // Mock da entidade que será "salva"
        PoupancaEntity savedEntity = new PoupancaEntity();
        savedEntity.setId(generatedId);
        savedEntity.setAgencia(reqDTO.getAgencia());
        savedEntity.setSaldo(reqDTO.getSaldo());
        // O número da conta será gerado, então não o definimos aqui

        // Mock do domínio que será retornado
        Poupanca domain = new Poupanca(
            new AccountId(generatedId),
            new Agencia(reqDTO.getAgencia()),
            new NumeroConta("12345-6"), // Um número qualquer, já que é gerado
            new Saldo(reqDTO.getSaldo())
        );

        when(repository.findByNumeroConta(anyString())).thenReturn(Optional.empty());
        when(repository.save(any(PoupancaEntity.class))).thenReturn(savedEntity);
        when(mapper.toDomain(savedEntity)).thenReturn(domain);

        // Act
        Conta resultado = useCase.execute(reqDTO);

        // Assert
        assertNotNull(resultado);
        assertEquals(generatedId, resultado.getId().getValue());

        // Captura a entidade que foi passada para o save
        ArgumentCaptor<PoupancaEntity> entityCaptor = ArgumentCaptor.forClass(PoupancaEntity.class);
        verify(repository).save(entityCaptor.capture());
        
        // Verifica se os dados do DTO foram corretamente passados para a entidade
        PoupancaEntity capturedEntity = entityCaptor.getValue();
        assertNull(capturedEntity.getId()); // O ID deve ser nulo antes de salvar
        assertEquals(reqDTO.getAgencia(), capturedEntity.getAgencia());
        assertNotNull(capturedEntity.getNumeroConta()); // Garante que um número foi gerado
    }

    @Test
    void deveLancarErroQuandoDtoForNulo() {
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(null));
        verify(repository, never()).save(any());
    }

    @Test
    void deveLancarErroQuandoTipoContaInvalido() {
        reqDTO.setTipoConta("INVALIDO");
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(reqDTO));
        verify(repository, never()).save(any());
    }
}
