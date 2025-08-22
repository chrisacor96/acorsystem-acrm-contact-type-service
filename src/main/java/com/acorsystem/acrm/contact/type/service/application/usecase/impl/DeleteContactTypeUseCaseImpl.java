package com.acorsystem.acrm.contact.type.service.application.usecase.impl;

import com.acorsystem.acrm.contact.type.service.application.usecase.DeleteContactTypeUseCase;
import com.acorsystem.acrm.contact.type.service.domain.port.ContactTypeRepositoryPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
@Slf4j
public class DeleteContactTypeUseCaseImpl implements DeleteContactTypeUseCase {

    private final ContactTypeRepositoryPort contactTypeRepositoryPort;

    public DeleteContactTypeUseCaseImpl(ContactTypeRepositoryPort contactTypeRepositoryPort) {
        this.contactTypeRepositoryPort = contactTypeRepositoryPort;
    }

    @Override
    public boolean delete(Long id) {
        log.info("Starting deletion of ContactType with id={}", id);

        try {
            if (contactTypeRepositoryPort.existsById(id)) {
                contactTypeRepositoryPort.deleteById(id);
                log.info("ContactType deleted successfully with id={}", id);
                return true;
            } else {
                log.warn("ContactType not found for deletion with id={}", id);
                return false;
            }
        } catch (Exception ex) {
            log.error("Error while deleting ContactType with id={}", id, ex);
            throw ex;
        }
    }

}
