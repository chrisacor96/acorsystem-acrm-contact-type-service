package com.acorsystem.acrm.contact.type.service.application.usecase.impl;

import com.acorsystem.acrm.contact.type.service.domain.port.ContactTypeRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeleteContactTypeUseCaseImplTest {

    @Mock
    private ContactTypeRepositoryPort contactTypeRepositoryPort;

    @InjectMocks
    private DeleteContactTypeUseCaseImpl deleteContactTypeUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldDeleteContactTypeSuccessfullyWhenExists() {
        Long id = 1L;

        when(contactTypeRepositoryPort.existsById(id)).thenReturn(true);
        doNothing().when(contactTypeRepositoryPort).deleteById(id);

        boolean result = deleteContactTypeUseCase.delete(id);

        assertThat(result).isTrue();

        verify(contactTypeRepositoryPort, times(1)).existsById(id);
        verify(contactTypeRepositoryPort, times(1)).deleteById(id);
    }

    @Test
    void shouldReturnFalseWhenContactTypeDoesNotExist() {
        Long id = 2L;

        when(contactTypeRepositoryPort.existsById(id)).thenReturn(false);

        boolean result = deleteContactTypeUseCase.delete(id);

        assertThat(result).isFalse();

        verify(contactTypeRepositoryPort, times(1)).existsById(id);
        verify(contactTypeRepositoryPort, never()).deleteById(anyLong());
    }

    @Test
    void shouldThrowExceptionWhenRepositoryFails() {
        Long id = 3L;
        String errorMessage = "DB error";

        when(contactTypeRepositoryPort.existsById(id)).thenThrow(new RuntimeException(errorMessage));

        assertThatThrownBy(() -> deleteContactTypeUseCase.delete(id))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining(errorMessage);

        verify(contactTypeRepositoryPort, times(1)).existsById(id);
        verify(contactTypeRepositoryPort, never()).deleteById(anyLong());
    }

}
