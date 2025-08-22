package com.acorsystem.acrm.contact.type.service.application.usecase.impl;

import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.domain.port.ContactTypeRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class GetContactTypeByIdUseCaseImplTest {

    @Mock
    private ContactTypeRepositoryPort contactTypeRepositoryPort;

    @InjectMocks
    private GetContactTypeByIdUseCaseImpl getContactTypeByIdUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnContactTypeWhenExists() {
        Long id = 1L;
        String name = "Cliente";

        ContactType contactType = ContactType.builder()
                .id(id)
                .name(name)
                .build();

        when(contactTypeRepositoryPort.findById(id)).thenReturn(Optional.of(contactType));

        Optional<ContactType> result = getContactTypeByIdUseCase.getById(id);

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(id);
        assertThat(result.get().getName()).isEqualTo(name);

        verify(contactTypeRepositoryPort, times(1)).findById(id);
    }

    @Test
    void shouldReturnEmptyWhenContactTypeDoesNotExist() {
        Long id = 2L;

        when(contactTypeRepositoryPort.findById(id)).thenReturn(Optional.empty());

        Optional<ContactType> result = getContactTypeByIdUseCase.getById(id);

        assertThat(result).isEmpty();

        verify(contactTypeRepositoryPort, times(1)).findById(id);
    }

    @Test
    void shouldThrowExceptionWhenRepositoryFails() {
        Long id = 3L;
        String errorMessage = "DB error";

        when(contactTypeRepositoryPort.findById(id)).thenThrow(new RuntimeException(errorMessage));

        assertThatThrownBy(() -> getContactTypeByIdUseCase.getById(id))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining(errorMessage);

        verify(contactTypeRepositoryPort, times(1)).findById(id);
    }

}
