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

class UpdateContactTypeUseCaseImplTest {

    @Mock
    private ContactTypeRepositoryPort contactTypeRepositoryPort;

    @InjectMocks
    private UpdateContactTypeUseCaseImpl updateContactTypeUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldUpdateContactTypeSuccessfullyWhenExists() {
        Long id = 1L;
        String nameClienteActualizado = "Cliente Actualizado";
        String descriptionNueva = "Desc nueva";

        ContactType existingContactType = ContactType.builder()
                .id(id)
                .name("Cliente")
                .description("Desc antigua")
                .build();

        ContactType newContactTypeData = ContactType.builder()
                .name(nameClienteActualizado)
                .description(descriptionNueva)
                .build();

        ContactType savedContactType = ContactType.builder()
                .id(id)
                .name(nameClienteActualizado)
                .description(descriptionNueva)
                .build();

        when(contactTypeRepositoryPort.findById(id)).thenReturn(Optional.of(existingContactType));
        when(contactTypeRepositoryPort.save(existingContactType)).thenReturn(savedContactType);

        Optional<ContactType> result = updateContactTypeUseCase.update(id, newContactTypeData);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo(nameClienteActualizado);
        assertThat(result.get().getDescription()).isEqualTo(descriptionNueva);

        verify(contactTypeRepositoryPort, times(1)).findById(id);
        verify(contactTypeRepositoryPort, times(1)).save(existingContactType);
    }

    @Test
    void shouldReturnEmptyWhenContactTypeDoesNotExist() {
        Long id = 2L;
        ContactType newContactTypeData = ContactType.builder()
                .name("Cliente")
                .description("Desc")
                .build();

        when(contactTypeRepositoryPort.findById(id)).thenReturn(Optional.empty());

        Optional<ContactType> result = updateContactTypeUseCase.update(id, newContactTypeData);

        assertThat(result).isEmpty();

        verify(contactTypeRepositoryPort, times(1)).findById(id);
        verify(contactTypeRepositoryPort, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenRepositoryFails() {
        Long id = 3L;
        String errorMessage = "DB error";
        ContactType newContactTypeData = ContactType.builder()
                .name("Cliente")
                .description("Desc")
                .build();

        when(contactTypeRepositoryPort.findById(id)).thenThrow(new RuntimeException(errorMessage));

        assertThatThrownBy(() -> updateContactTypeUseCase.update(id, newContactTypeData))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining(errorMessage);

        verify(contactTypeRepositoryPort, times(1)).findById(id);
        verify(contactTypeRepositoryPort, never()).save(any());
    }

}
