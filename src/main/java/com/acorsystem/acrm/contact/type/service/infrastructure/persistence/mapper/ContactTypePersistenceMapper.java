package com.acorsystem.acrm.contact.type.service.infrastructure.persistence.mapper;

import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.infrastructure.persistence.entity.ContactTypeEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ContactTypePersistenceMapper {

    ContactType toModel(ContactTypeEntity entity);
    ContactTypeEntity toEntity(ContactType model);

}
