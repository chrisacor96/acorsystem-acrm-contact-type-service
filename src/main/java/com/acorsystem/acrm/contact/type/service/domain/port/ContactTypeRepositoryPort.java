package com.acorsystem.acrm.contact.type.service.domain.port;

import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;

import java.util.List;
import java.util.Optional;

public interface ContactTypeRepositoryPort {

    List<ContactType> findAll();
    Optional<ContactType> findById(Long id);
    ContactType save(ContactType contactType);
    boolean existsById(Long id);
    void deleteById(Long id);

}
