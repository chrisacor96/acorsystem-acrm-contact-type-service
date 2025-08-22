package com.acorsystem.acrm.contact.type.service.application.usecase;

import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;

public interface CreateContactTypeUseCase {

    ContactType create(ContactType contactType);

}
