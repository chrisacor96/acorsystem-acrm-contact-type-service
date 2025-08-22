package com.acorsystem.acrm.contact.type.service.application.usecase.impl;

import com.acorsystem.acrm.contact.type.service.application.usecase.UpdateContactTypeUseCase;
import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.domain.port.ContactTypeRepositoryPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@Transactional
@Slf4j
public class UpdateContactTypeUseCaseImpl implements UpdateContactTypeUseCase {

    private final ContactTypeRepositoryPort contactTypeRepositoryPort;

    public UpdateContactTypeUseCaseImpl(ContactTypeRepositoryPort contactTypeRepositoryPort) {
        this.contactTypeRepositoryPort = contactTypeRepositoryPort;
    }

    @Override
    public Optional<ContactType> update(Long id, ContactType contactType) {
        log.info("Starting update of ContactType with id={}", id);
        log.debug("New ContactType data: {}", contactType);

        try {
            Optional<ContactType> updated = contactTypeRepositoryPort.findById(id).map(existing -> {
                log.debug("Existing ContactType before update: {}", existing);

                existing.setName(contactType.getName());
                existing.setDescription(contactType.getDescription());

                ContactType saved = contactTypeRepositoryPort.save(existing);

                log.info("ContactType updated successfully with id={}", id);
                log.debug("Updated ContactType: {}", saved);

                return saved;
            });

            if (updated.isEmpty()) {
                log.warn("No ContactType found to update with id={}", id);
            }

            return updated;

        } catch (Exception ex) {
            log.error("Error while updating ContactType with id={}", id, ex);
            throw ex;
        }
    }

}
