package com.acorsystem.acrm.contact.type.service.infrastructure.controller;

import com.acorsystem.acrm.contact.type.service.application.usecase.*;
import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.infrastructure.controller.dto.mapper.ContactTypeDTOMapper;
import com.acorsystem.acrm.contact.type.service.infrastructure.controller.dto.request.ContactTypeRequest;
import com.acorsystem.acrm.contact.type.service.infrastructure.controller.dto.response.ContactTypeResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/contact-types")
@Slf4j
@Tag(
        name = "Contact Types",
        description = "Operaciones para gestionar Tipos de Contacto en el CRM"
)
public class ContactTypeController {

    private final ContactTypeDTOMapper contactTypeMapper;
    private final GetAllContactTypesUseCase getAllContactTypesUseCase;
    private final GetContactTypeByIdUseCase getContactTypeByIdUseCase;
    private final CreateContactTypeUseCase createContactTypeUseCase;
    private final UpdateContactTypeUseCase updateContactTypeUseCase;
    private final DeleteContactTypeUseCase deleteContactTypeUseCase;

    public ContactTypeController(GetAllContactTypesUseCase getAllContactTypesUseCase,
                                 GetContactTypeByIdUseCase getContactTypeByIdUseCase,
                                 CreateContactTypeUseCase createContactTypeUseCase,
                                 UpdateContactTypeUseCase updateContactTypeUseCase,
                                 DeleteContactTypeUseCase deleteContactTypeUseCase,
                                 ContactTypeDTOMapper contactTypeMapper) {
        this.getAllContactTypesUseCase = getAllContactTypesUseCase;
        this.getContactTypeByIdUseCase = getContactTypeByIdUseCase;
        this.createContactTypeUseCase = createContactTypeUseCase;
        this.updateContactTypeUseCase = updateContactTypeUseCase;
        this.deleteContactTypeUseCase = deleteContactTypeUseCase;
        this.contactTypeMapper = contactTypeMapper;
    }

    @GetMapping
    @Operation(
            summary = "Listar todos los tipos de contacto",
            description = "Devuelve una lista con todos los tipos de contacto registrados",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Lista obtenida exitosamente",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ContactTypeResponse.class))
                    )
            }
    )
    public ResponseEntity<List<ContactTypeResponse>> getAll() {
        log.info("Received request to list all ContactTypes");

        List<ContactTypeResponse> response = getAllContactTypesUseCase.getAll()
                .stream().map(contactTypeMapper::toResponse).collect(Collectors.toList());

        log.info("Returning {} ContactTypes", response.size());
        log.debug("ContactTypes: {}", response);

        return ResponseEntity.ok(response);
    }

    // ---------- GET BY ID ----------
    @GetMapping("/{id}")
    @Operation(
            summary = "Obtener un tipo de contacto por ID",
            description = "Devuelve un tipo de contacto según su identificador",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Tipo de contacto encontrado",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ContactTypeResponse.class))),
                    @ApiResponse(responseCode = "404", description = "Tipo de contacto no encontrado",
                            content = @Content)
            }
    )
    public ResponseEntity<ContactTypeResponse> getById(@PathVariable Long id) {
        log.info("Received request to get ContactType with id={}", id);

        return getContactTypeByIdUseCase.getById(id)
                .map(contactType -> {
                    ContactTypeResponse contactTypeResponse = contactTypeMapper.toResponse(contactType);
                    log.info("ContactType found with id={}", id);
                    return ResponseEntity.ok(contactTypeResponse);
                })
                .orElseGet(() -> {
                    log.warn("ContactType not found with id={}", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    @Operation(
            summary = "Crear un nuevo tipo de contacto",
            description = "Registra un nuevo tipo de contacto en el sistema",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Tipo de contacto creado exitosamente",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ContactTypeResponse.class))
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Error en la validación de datos",
                            content = @Content
                    )
            }
    )
    public ResponseEntity<ContactTypeResponse> create(
            @Valid @RequestBody ContactTypeRequest contactTypeRequest) {

        log.info("Received request to create ContactType");
        log.debug("Request body: {}", contactTypeRequest);

        ContactType contactType = contactTypeMapper.toModel(contactTypeRequest);

        ContactType createdContactType = createContactTypeUseCase.create(contactType);
        ContactTypeResponse contactTypeResponse = contactTypeMapper.toResponse(createdContactType);

        log.info("ContactType created successfully with id={}", contactTypeResponse.getId());
        log.debug("Response body: {}", contactTypeResponse);

        return ResponseEntity.status(201).body(contactTypeResponse);

    }


    // ---------- UPDATE ----------
    @PutMapping("/{id}")
    @Operation(
            summary = "Actualizar un tipo de contacto",
            description = "Actualiza los datos de un tipo de contacto existente",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Tipo de contacto actualizado exitosamente",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ContactTypeResponse.class))),
                    @ApiResponse(responseCode = "404", description = "Tipo de contacto no encontrado", content = @Content)
            }
    )
    public ResponseEntity<ContactTypeResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody ContactTypeRequest contactTypeRequest) {

        log.info("Received request to update ContactType with id={}", id);

        ContactType contactType = contactTypeMapper.toModel(contactTypeRequest);

        return updateContactTypeUseCase.update(id, contactType)
                .map(updated -> {
                    ContactTypeResponse contactTypeResponse = contactTypeMapper.toResponse(updated);
                    log.info("ContactType updated successfully with id={}", id);
                    return ResponseEntity.ok(contactTypeResponse);
                })
                .orElseGet(() -> {
                    log.warn("ContactType not found for update with id={}", id);
                    return ResponseEntity.notFound().build();
                });
    }

    // ---------- DELETE ----------
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Eliminar un tipo de contacto",
            description = "Elimina un tipo de contacto existente por su ID",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Tipo de contacto eliminado exitosamente", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Tipo de contacto no encontrado", content = @Content)
            }
    )
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Received request to delete ContactType with id={}", id);

        boolean deleted = deleteContactTypeUseCase.delete(id);

        if (deleted) {
            log.info("ContactType deleted successfully with id={}", id);
            return ResponseEntity.noContent().build();
        } else {
            log.warn("ContactType not found for deletion with id={}", id);
            return ResponseEntity.notFound().build();
        }
    }

}
