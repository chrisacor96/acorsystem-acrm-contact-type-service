package com.acorsystem.acrm.contact.type.service.application.usecase;

import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;

import java.util.List;

public interface GetAllContactTypesUseCase {

    List<ContactType> getAll();

}
