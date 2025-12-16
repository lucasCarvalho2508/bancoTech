package com.lucascarvalho2508.bancotech.service.useCase;

import com.lucascarvalho2508.bancotech.persistence.repository.ContaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeletarContaUseCaseTest {

    @Mock
    private ContaRepository repository;

    @InjectMocks
    private DeletarContaUseCase useCase;

    @Test
    void deveDeletarContaComSucesso() {
        // Arrange
        UUID id = UUID.randomUUID();
        when(repository.existsById(id)).thenReturn(true);
        doNothing().when(repository).deleteById(id);

        // Act
        useCase.execute(id);

        // Assert
        verify(repository).existsById(id);
        verify(repository).deleteById(id);
    }

    @Test
    void deveLancarErroAoTentarDeletarContaInexistente() {
        // Arrange
        UUID id = UUID.randomUUID();
        when(repository.existsById(id)).thenReturn(false);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(id));
        verify(repository).existsById(id);
        verify(repository, never()).deleteById(id);
    }
}
