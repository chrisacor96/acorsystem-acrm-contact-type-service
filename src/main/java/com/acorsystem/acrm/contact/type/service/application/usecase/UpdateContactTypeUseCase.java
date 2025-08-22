package com.acorsystem.acrm.contact.type.service.application.usecase;

import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;

import java.util.Optional;

public interface UpdateContactTypeUseCase {

    Optional<ContactType> update(Long id, ContactType contactType);

}
