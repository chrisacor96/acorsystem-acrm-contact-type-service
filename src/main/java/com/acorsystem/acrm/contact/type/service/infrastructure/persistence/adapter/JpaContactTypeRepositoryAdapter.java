package com.acorsystem.acrm.contact.type.service.infrastructure.persistence.adapter;

import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.domain.port.ContactTypeRepositoryPort;
import com.acorsystem.acrm.contact.type.service.infrastructure.persistence.entity.ContactTypeEntity;
import com.acorsystem.acrm.contact.type.service.infrastructure.persistence.mapper.ContactTypePersistenceMapper;
import com.acorsystem.acrm.contact.type.service.infrastructure.persistence.repository.JpaContactTypeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@Slf4j
public class JpaContactTypeRepositoryAdapter implements ContactTypeRepositoryPort {

    private final JpaContactTypeRepository jpaContactTypeRepository;
    private final ContactTypePersistenceMapper contactTypeMapper;

    public JpaContactTypeRepositoryAdapter(JpaContactTypeRepository jpaContactTypeRepository,
                                           ContactTypePersistenceMapper contactTypeMapper) {
        this.jpaContactTypeRepository = jpaContactTypeRepository;
        this.contactTypeMapper = contactTypeMapper;
    }

    @Override
    public List<ContactType> findAll() {
        log.debug("Fetching all active ContactTypes (status=true)...");
        try {
            List<ContactType> contactTypes = jpaContactTypeRepository.findByStatusTrue()
                    .stream()
                    .map(contactTypeMapper::toModel)
                    .collect(Collectors.toList());

            log.info("Retrieved {} active ContactTypes", contactTypes.size());
            log.debug("ContactTypes retrieved: {}", contactTypes);

            return contactTypes;
        } catch (Exception ex) {
            log.error("Error fetching active ContactTypes", ex);
            throw ex;
        }
    }

    @Override
    public Optional<ContactType> findById(Long id) {
        log.debug("Fetching ContactType by id={} with status=true", id);
        try {
            return jpaContactTypeRepository.findByIdAndStatusTrue(id)
                    .map(contactTypeMapper::toModel);
        } catch (Exception ex) {
            log.error("Error fetching ContactType by id={} with status=true", id, ex);
            throw ex;
        }
    }

    @Override
    public ContactType save(ContactType contactType) {
        log.debug("Mapping ContactType model to entity: {}", contactType);
        try {
            ContactTypeEntity contactTypeEntity = contactTypeMapper.toEntity(contactType);
            ContactTypeEntity savedContactTypeEntity = jpaContactTypeRepository.save(contactTypeEntity);
            ContactType savedContactType = contactTypeMapper.toModel(savedContactTypeEntity);

            log.info("ContactType '{}' saved with id {}", savedContactType.getName(), savedContactType.getId());
            log.debug("Saved ContactType full details: {}", savedContactType);

            return savedContactType;
        } catch (Exception ex) {
            log.error("Error saving ContactType: {}", contactType, ex);
            throw ex;
        }
    }

    @Override
    public boolean existsById(Long id) {
        log.debug("Checking existence of ContactType with id={}", id);
        try {
            boolean exists = jpaContactTypeRepository.existsById(id);
            log.info("ContactType with id={} exists? {}", id, exists);
            return exists;
        } catch (Exception ex) {
            log.error("Error checking existence of ContactType with id={}", id, ex);
            throw ex;
        }
    }

    @Override
    public void deleteById(Long id) {
        log.debug("Logical deletion of ContactType with id={} (setting status=false)", id);
        try {
            Optional<ContactTypeEntity> optionalEntity = jpaContactTypeRepository.findById(id);

            if (optionalEntity.isPresent()) {
                ContactTypeEntity entity = optionalEntity.get();
                entity.setStatus(false); // 👈 eliminación lógica
                jpaContactTypeRepository.save(entity);

                log.info("ContactType with id={} marked as inactive (status=false)", id);
            } else {
                log.warn("ContactType with id={} not found for logical deletion", id);
            }
        } catch (Exception ex) {
            log.error("Error performing logical deletion for ContactType with id={}", id, ex);
            throw ex;
        }
    }

}
