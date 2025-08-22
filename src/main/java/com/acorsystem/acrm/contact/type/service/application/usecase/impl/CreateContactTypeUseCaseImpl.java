package com.acorsystem.acrm.contact.type.service.application.usecase.impl;

import com.acorsystem.acrm.contact.type.service.application.usecase.CreateContactTypeUseCase;
import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.domain.port.ContactTypeRepositoryPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
@Slf4j
public class CreateContactTypeUseCaseImpl implements CreateContactTypeUseCase {

    private final ContactTypeRepositoryPort contactTypeRepositoryPort;

    public CreateContactTypeUseCaseImpl(ContactTypeRepositoryPort contactTypeRepositoryPort) {
        this.contactTypeRepositoryPort = contactTypeRepositoryPort;
    }

    @Override
    public ContactType create(ContactType contactType) {

        log.info("Starting creation of ContactType with name={}", contactType.getName());
        log.debug("ContactType to save: {}", contactType);

        try {
            ContactType savedContactType = contactTypeRepositoryPort.save(contactType);
            log.info("ContactType created successfully with id={}", savedContactType.getId());
            log.debug("Saved ContactType: {}", savedContactType);
            return savedContactType;
        } catch (Exception ex) {
            log.error("Error while creating ContactType: {}", contactType, ex);
            throw ex;
        }

    }

}
