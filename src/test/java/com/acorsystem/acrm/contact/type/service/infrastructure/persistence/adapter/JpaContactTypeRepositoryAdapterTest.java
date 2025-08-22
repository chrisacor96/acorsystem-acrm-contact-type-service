package com.acorsystem.acrm.contact.type.service.infrastructure.persistence.adapter;

import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.infrastructure.persistence.entity.ContactTypeEntity;
import com.acorsystem.acrm.contact.type.service.infrastructure.persistence.mapper.ContactTypePersistenceMapper;
import com.acorsystem.acrm.contact.type.service.infrastructure.persistence.repository.JpaContactTypeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class JpaContactTypeRepositoryAdapterTest {

    @Mock
    private JpaContactTypeRepository jpaRepository;

    @Mock
    private ContactTypePersistenceMapper mapper;

    @InjectMocks
    private JpaContactTypeRepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // ========================= findAll =========================
    @Test
    void shouldReturnListOfContactTypes() {
        ContactTypeEntity entity1 = ContactTypeEntity.builder().id(1L).name("Cliente").status(true).build();
        ContactTypeEntity entity2 = ContactTypeEntity.builder().id(2L).name("Proveedor").status(true).build();
        ContactType model1 = ContactType.builder().id(1L).name("Cliente").build();
        ContactType model2 = ContactType.builder().id(2L).name("Proveedor").build();

        when(jpaRepository.findByStatusTrue()).thenReturn(List.of(entity1, entity2));
        when(mapper.toModel(entity1)).thenReturn(model1);
        when(mapper.toModel(entity2)).thenReturn(model2);

        List<ContactType> result = adapter.findAll();

        assertThat(result).hasSize(2);
        assertThat(result).extracting(ContactType::getName).containsExactly("Cliente", "Proveedor");

        verify(jpaRepository).findByStatusTrue();
        verify(mapper).toModel(entity1);
        verify(mapper).toModel(entity2);
    }

    @Test
    void shouldReturnEmptyListWhenNoContactTypes() {
        when(jpaRepository.findByStatusTrue()).thenReturn(List.of());

        List<ContactType> result = adapter.findAll();

        assertThat(result).isEmpty();
        verify(jpaRepository).findByStatusTrue();
        verifyNoInteractions(mapper);
    }

    @Test
    void shouldThrowException_whenFindAllFails() {
        when(jpaRepository.findByStatusTrue()).thenThrow(new RuntimeException("DB error"));

        assertThatThrownBy(() -> adapter.findAll())
                .isInstanceOf(RuntimeException.class)
                .hasMessage("DB error");

        verify(jpaRepository).findByStatusTrue();
        verifyNoInteractions(mapper);
    }

    // ========================= findById =========================
    @Test
    void shouldFindByIdWhenExists() {
        ContactTypeEntity entity = ContactTypeEntity.builder().id(1L).name("Cliente").status(true).build();
        ContactType model = ContactType.builder().id(1L).name("Cliente").build();

        when(jpaRepository.findByIdAndStatusTrue(1L)).thenReturn(Optional.of(entity));
        when(mapper.toModel(entity)).thenReturn(model);

        Optional<ContactType> result = adapter.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Cliente");

        verify(jpaRepository).findByIdAndStatusTrue(1L);
        verify(mapper).toModel(entity);
    }

    @Test
    void shouldReturnEmptyOptionalWhenFindByIdNotFound() {
        when(jpaRepository.findByIdAndStatusTrue(1L)).thenReturn(Optional.empty());

        Optional<ContactType> result = adapter.findById(1L);

        assertThat(result).isEmpty();
        verify(jpaRepository).findByIdAndStatusTrue(1L);
        verifyNoInteractions(mapper);
    }

    @Test
    void shouldThrowException_whenFindByIdFails() {
        when(jpaRepository.findByIdAndStatusTrue(1L)).thenThrow(new RuntimeException("DB error"));

        assertThatThrownBy(() -> adapter.findById(1L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("DB error");

        verify(jpaRepository).findByIdAndStatusTrue(1L);
        verifyNoInteractions(mapper);
    }

    // ========================= save =========================
    @Test
    void shouldSaveContactType() {
        ContactType model = ContactType.builder().id(null).name("Cliente").build();
        ContactTypeEntity entity = ContactTypeEntity.builder().id(null).name("Cliente").status(true).build();
        ContactTypeEntity savedEntity = ContactTypeEntity.builder().id(1L).name("Cliente").status(true).build();
        ContactType savedModel = ContactType.builder().id(1L).name("Cliente").build();

        when(mapper.toEntity(model)).thenReturn(entity);
        when(jpaRepository.save(entity)).thenReturn(savedEntity);
        when(mapper.toModel(savedEntity)).thenReturn(savedModel);

        ContactType result = adapter.save(model);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Cliente");

        verify(mapper).toEntity(model);
        verify(jpaRepository).save(entity);
        verify(mapper).toModel(savedEntity);
    }

    @Test
    void shouldThrowException_whenSaveFails() {
        ContactType model = ContactType.builder().id(null).name("Cliente").build();
        ContactTypeEntity entity = ContactTypeEntity.builder().id(null).name("Cliente").status(true).build();

        when(mapper.toEntity(model)).thenReturn(entity);
        when(jpaRepository.save(entity)).thenThrow(new RuntimeException("Save failed"));

        assertThatThrownBy(() -> adapter.save(model))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Save failed");

        verify(mapper).toEntity(model);
        verify(jpaRepository).save(entity);
        verify(mapper, never()).toModel(any());
    }

    // ========================= existsById =========================
    @Test
    void shouldCheckExistsById() {
        when(jpaRepository.existsById(1L)).thenReturn(true);

        boolean exists = adapter.existsById(1L);

        assertThat(exists).isTrue();
        verify(jpaRepository).existsById(1L);
    }

    @Test
    void shouldReturnFalseWhenExistsByIdNotFound() {
        when(jpaRepository.existsById(2L)).thenReturn(false);

        boolean exists = adapter.existsById(2L);

        assertThat(exists).isFalse();
        verify(jpaRepository).existsById(2L);
    }

    @Test
    void shouldThrowException_whenExistsByIdFails() {
        when(jpaRepository.existsById(1L)).thenThrow(new RuntimeException("Check failed"));

        assertThatThrownBy(() -> adapter.existsById(1L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Check failed");

        verify(jpaRepository).existsById(1L);
    }

    // ========================= deleteById =========================
    @Test
    void shouldDeleteByIdWhenExists() {
        ContactTypeEntity entity = ContactTypeEntity.builder().id(1L).name("Cliente").status(true).build();
        when(jpaRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(jpaRepository.save(entity)).thenReturn(entity);

        adapter.deleteById(1L);

        assertThat(entity.getStatus()).isFalse();
        verify(jpaRepository).findById(1L);
        verify(jpaRepository).save(entity);
    }

    @Test
    void shouldDoNothingWhenDeleteByIdNotFound() {
        when(jpaRepository.findById(1L)).thenReturn(Optional.empty());

        adapter.deleteById(1L);

        verify(jpaRepository).findById(1L);
        verify(jpaRepository, never()).save(any());
    }

    @Test
    void shouldThrowException_whenDeleteByIdFails() {
        when(jpaRepository.findById(1L)).thenThrow(new RuntimeException("Delete failed"));

        assertThatThrownBy(() -> adapter.deleteById(1L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Delete failed");

        verify(jpaRepository).findById(1L);
    }

    // ========================= Setters/Getters Coverage =========================
    @Test
    void shouldSetAndGetFieldsUsingSetters() {
        LocalDateTime created = LocalDateTime.now();
        LocalDateTime updated = created.plusHours(2);

        ContactTypeEntity entity = new ContactTypeEntity();
        entity.setId(2L);
        entity.setName("Proveedor");
        entity.setDescription("Entidad proveedor");
        entity.setCreatedUser("user1");
        entity.setCreatedDate(created);
        entity.setUpdatedUser("user2");
        entity.setUpdatedDate(updated);
        entity.setStatus(false);

        assertThat(entity.getId()).isEqualTo(2L);
        assertThat(entity.getName()).isEqualTo("Proveedor");
        assertThat(entity.getDescription()).isEqualTo("Entidad proveedor");
        assertThat(entity.getCreatedUser()).isEqualTo("user1");
        assertThat(entity.getCreatedDate()).isEqualTo(created);
        assertThat(entity.getUpdatedUser()).isEqualTo("user2");
        assertThat(entity.getUpdatedDate()).isEqualTo(updated);
        assertThat(entity.getStatus()).isFalse();
    }
}
