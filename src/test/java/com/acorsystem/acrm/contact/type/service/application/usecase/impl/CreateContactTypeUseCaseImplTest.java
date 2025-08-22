package com.acorsystem.acrm.contact.type.service.application.usecase.impl;

import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.domain.port.ContactTypeRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class CreateContactTypeUseCaseImplTest {

    @Mock
    private ContactTypeRepositoryPort contactTypeRepositoryPort;

    @InjectMocks
    private CreateContactTypeUseCaseImpl createContactTypeUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldCreateContactTypeSuccessfully() {
        Long id = 1L;
        String name = "Proveedor";

        ContactType contactTypeToSave = ContactType.builder()
                .name(name)
                .build();

        ContactType savedContactType = ContactType.builder()
                .id(id)
                .name(name)
                .build();

        when(contactTypeRepositoryPort.save(contactTypeToSave)).thenReturn(savedContactType);

        ContactType result = createContactTypeUseCase.create(contactTypeToSave);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(id);
        assertThat(result.getName()).isEqualTo(name);

        verify(contactTypeRepositoryPort, times(1)).save(contactTypeToSave);
    }

    @Test
    void shouldThrowExceptionWhenRepositoryFails() {
        String errorMessage = "DB error";

        ContactType contactTypeToSave = ContactType.builder()
                .name("Proveedor")
                .build();

        when(contactTypeRepositoryPort.save(contactTypeToSave)).thenThrow(new RuntimeException(errorMessage));

        assertThatThrownBy(() -> createContactTypeUseCase.create(contactTypeToSave))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining(errorMessage);

        verify(contactTypeRepositoryPort, times(1)).save(contactTypeToSave);
    }

}
