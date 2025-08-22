package com.acorsystem.acrm.contact.type.service.application.usecase.impl;

import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.domain.port.ContactTypeRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class GetAllContactTypesUseCaseImplTest {

    @Mock
    private ContactTypeRepositoryPort contactTypeRepositoryPort;

    @InjectMocks
    private GetAllContactTypesUseCaseImpl getAllContactTypesUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnListOfContactTypes() {
        String nameCliente = "Cliente";
        String nameProveedor = "Proveedor";

        ContactType contactType1 = ContactType.builder()
                .id(1L)
                .name(nameCliente)
                .build();

        ContactType contactType2 = ContactType.builder()
                .id(2L)
                .name(nameProveedor)
                .build();

        when(contactTypeRepositoryPort.findAll()).thenReturn(List.of(contactType1, contactType2));

        List<ContactType> result = getAllContactTypesUseCase.getAll();

        assertThat(result).isNotNull();
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getName()).isEqualTo(nameCliente);
        assertThat(result.get(1).getName()).isEqualTo(nameProveedor);

        verify(contactTypeRepositoryPort, times(1)).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoContactTypesExist() {
        when(contactTypeRepositoryPort.findAll()).thenReturn(List.of());

        List<ContactType> result = getAllContactTypesUseCase.getAll();

        assertThat(result).isNotNull();
        assertThat(result).isEmpty();

        verify(contactTypeRepositoryPort, times(1)).findAll();
    }

    @Test
    void shouldThrowException_whenRepositoryFails() {
        String errorMessage = "DB error";

        when(contactTypeRepositoryPort.findAll()).thenThrow(new RuntimeException(errorMessage));

        assertThatThrownBy(() -> getAllContactTypesUseCase.getAll())
                .isInstanceOf(RuntimeException.class)
                .hasMessage(errorMessage);

        verify(contactTypeRepositoryPort, times(1)).findAll();
    }
}
