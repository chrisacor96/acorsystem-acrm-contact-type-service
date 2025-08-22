package com.acorsystem.acrm.contact.type.service.infrastructure.controller;

import com.acorsystem.acrm.contact.type.service.application.usecase.*;
import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.infrastructure.controller.dto.mapper.ContactTypeDTOMapper;
import com.acorsystem.acrm.contact.type.service.infrastructure.controller.dto.request.ContactTypeRequest;
import com.acorsystem.acrm.contact.type.service.infrastructure.controller.dto.response.ContactTypeResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class ContactTypeControllerTest {

    @Mock
    private ContactTypeDTOMapper contactTypeMapper;

    @Mock
    private GetAllContactTypesUseCase getAllContactTypesUseCase;

    @Mock
    private GetContactTypeByIdUseCase getContactTypeByIdUseCase;

    @Mock
    private CreateContactTypeUseCase createContactTypeUseCase;

    @Mock
    private UpdateContactTypeUseCase updateContactTypeUseCase;

    @Mock
    private DeleteContactTypeUseCase deleteContactTypeUseCase;

    @InjectMocks
    private ContactTypeController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnListOfContactTypes() {

        Long id = 1L;
        String name= "Cliente";

        ContactType contactType = ContactType.builder()
                .id(id)
                .name(name)
                .build();
        ContactTypeResponse response = ContactTypeResponse.builder()
                .id(id)
                .name(name)
                .build();

        when(getAllContactTypesUseCase.getAll()).thenReturn(List.of(contactType));
        when(contactTypeMapper.toResponse(contactType)).thenReturn(response);

        ResponseEntity<List<ContactTypeResponse>> result = controller.getAll();

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(result.getBody()).hasSize(1);
        assertThat(result.getBody().get(0).getName()).isEqualTo(name);

        verify(getAllContactTypesUseCase, times(1)).getAll();
        verify(contactTypeMapper, times(1)).toResponse(contactType);
    }

    @Test
    void shouldCreateContactTypeSuccessfully() {

        Long id = 2L;
        String name = " Proveedor";

        ContactTypeRequest contactTypeRequest = ContactTypeRequest.builder()
                .name(name)
                .build();

        ContactType contactType = ContactType.builder()
                .name(name)
                .build();

        ContactType createdContactType = ContactType.builder()
                .id(id)
                .name(name)
                .build();

        ContactTypeResponse contactTypeResponse = ContactTypeResponse.builder()
                .id(id)
                .name(name)
                .build();

        when(contactTypeMapper.toModel(contactTypeRequest)).thenReturn(contactType);
        when(createContactTypeUseCase.create(contactType)).thenReturn(createdContactType);
        when(contactTypeMapper.toResponse(createdContactType)).thenReturn(contactTypeResponse);

        ResponseEntity<ContactTypeResponse> result = controller.create(contactTypeRequest);

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(result.getBody()).isNotNull();
        assertThat(result.getBody().getId()).isEqualTo(id);

        verify(contactTypeMapper).toModel(contactTypeRequest);
        verify(createContactTypeUseCase).create(contactType);
        verify(contactTypeMapper).toResponse(createdContactType);
    }

    @Test
    void shouldReturnContactTypeById() {

        Long id = 1L;
        String name = "Cliente";

        ContactType contactType = ContactType.builder()
                .id(id)
                .name(name)
                .build();

        ContactTypeResponse contactTypeResponse = ContactTypeResponse.builder()
                .id(id)
                .name(name)
                .build();

        when(getContactTypeByIdUseCase.getById(id)).thenReturn(Optional.of(contactType));
        when(contactTypeMapper.toResponse(contactType)).thenReturn(contactTypeResponse);

        ResponseEntity<ContactTypeResponse> result = controller.getById(id);

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(result.getBody()).isNotNull();
        assertThat(result.getBody().getName()).isEqualTo(name);

        verify(getContactTypeByIdUseCase).getById(id);
        verify(contactTypeMapper).toResponse(contactType);
    }

    @Test
    void shouldReturnNotFoundWhenContactTypeDoesNotExist() {
        Long id = 99L;

        when(getContactTypeByIdUseCase.getById(id)).thenReturn(Optional.empty());

        ResponseEntity<ContactTypeResponse> result = controller.getById(id);

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(result.getBody()).isNull();

        verify(getContactTypeByIdUseCase).getById(id);
    }

    @Test
    void shouldUpdateContactTypeSuccessfully() {

        Long id = 1L;
        String name = "Actualizado";

        ContactTypeRequest contactTypeRequest = ContactTypeRequest.builder()
                .name(name)
                .build();

        ContactType contactType = ContactType.builder()
                .name(name)
                .build();

        ContactType updatedContactType = ContactType.builder()
                .id(id)
                .name(name)
                .build();

        ContactTypeResponse contactTypeResponse = ContactTypeResponse.builder()
                .id(id)
                .name(name)
                .build();

        when(contactTypeMapper.toModel(contactTypeRequest)).thenReturn(contactType);
        when(updateContactTypeUseCase.update(id, contactType)).thenReturn(Optional.of(updatedContactType));
        when(contactTypeMapper.toResponse(updatedContactType)).thenReturn(contactTypeResponse);

        ResponseEntity<ContactTypeResponse> result = controller.update(id, contactTypeRequest);

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(result.getBody()).isNotNull();
        assertThat(result.getBody().getName()).isEqualTo(name);

        verify(contactTypeMapper).toModel(contactTypeRequest);
        verify(updateContactTypeUseCase).update(id, contactType);
        verify(contactTypeMapper).toResponse(updatedContactType);
    }

    @Test
    void shouldReturnNotFoundWhenUpdatingNonExistingContactType() {

        Long id = 99L;
        String name = "Inexistente";

        ContactTypeRequest request = ContactTypeRequest.builder()
                .name(name)
                .build();

        ContactType domain = ContactType.builder()
                .name(name)
                .build();

        when(contactTypeMapper.toModel(request)).thenReturn(domain);
        when(updateContactTypeUseCase.update(id, domain)).thenReturn(Optional.empty());

        ResponseEntity<ContactTypeResponse> result = controller.update(id, request);

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);

        verify(contactTypeMapper).toModel(request);
        verify(updateContactTypeUseCase).update(id, domain);
    }

    @Test
    void shouldDeleteContactTypeSuccessfully() {
        Long id = 1L;

        when(deleteContactTypeUseCase.delete(id)).thenReturn(true);

        ResponseEntity<Void> result = controller.delete(id);

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);

        verify(deleteContactTypeUseCase).delete(id);
    }

    @Test
    void shouldReturnNotFoundWhenDeletingNonExistingContactType() {
        Long id = 99L;

        when(deleteContactTypeUseCase.delete(id)).thenReturn(false);

        ResponseEntity<Void> result = controller.delete(id);

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);

        verify(deleteContactTypeUseCase).delete(id);
    }
}
