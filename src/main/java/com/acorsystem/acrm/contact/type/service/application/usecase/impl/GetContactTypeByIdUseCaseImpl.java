package com.acorsystem.acrm.contact.type.service.application.usecase.impl;

import com.acorsystem.acrm.contact.type.service.application.usecase.GetContactTypeByIdUseCase;
import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.domain.port.ContactTypeRepositoryPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@Transactional(readOnly = true)
@Slf4j
public class GetContactTypeByIdUseCaseImpl implements GetContactTypeByIdUseCase {

    private final ContactTypeRepositoryPort contactTypeRepositoryPort;

    public GetContactTypeByIdUseCaseImpl(ContactTypeRepositoryPort contactTypeRepositoryPort) {
        this.contactTypeRepositoryPort = contactTypeRepositoryPort;
    }

    @Override
    public Optional<ContactType> getById(Long id) {
        log.info("Starting search for ContactType with id={}", id);

        try {
            Optional<ContactType> result = contactTypeRepositoryPort.findById(id);

            if (result.isPresent()) {
                log.info("ContactType found with id={}", id);
                log.debug("Found ContactType: {}", result.get());
            } else {
                log.warn("No ContactType found with id={}", id);
            }

            return result;

        } catch (Exception ex) {
            log.error("Error while searching for ContactType with id={}", id, ex);
            throw ex;
        }
    }

}
