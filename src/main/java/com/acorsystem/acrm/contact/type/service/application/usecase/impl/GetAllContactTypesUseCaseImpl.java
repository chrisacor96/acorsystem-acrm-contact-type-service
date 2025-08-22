package com.acorsystem.acrm.contact.type.service.application.usecase.impl;

import com.acorsystem.acrm.contact.type.service.application.usecase.GetAllContactTypesUseCase;
import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.domain.port.ContactTypeRepositoryPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional(readOnly = true)
@Slf4j
public class GetAllContactTypesUseCaseImpl implements GetAllContactTypesUseCase {

    private final ContactTypeRepositoryPort contactTypeRepositoryPort;

    public GetAllContactTypesUseCaseImpl(ContactTypeRepositoryPort contactTypeRepositoryPort) {
        this.contactTypeRepositoryPort = contactTypeRepositoryPort;
    }

    @Override
    public List<ContactType> getAll() {
        log.info("Starting retrieval of all ContactTypes");

        try {
            List<ContactType> contactTypes = contactTypeRepositoryPort.findAll();

            if (contactTypes.isEmpty()) {
                log.warn("No ContactTypes found in repository");
            } else {
                log.info("Successfully retrieved {} ContactTypes", contactTypes.size());
                log.debug("ContactTypes retrieved: {}", contactTypes);
            }

            return contactTypes;

        } catch (Exception ex) {
            log.error("Error while fetching all ContactTypes", ex);
            throw ex;
        }
    }
}
