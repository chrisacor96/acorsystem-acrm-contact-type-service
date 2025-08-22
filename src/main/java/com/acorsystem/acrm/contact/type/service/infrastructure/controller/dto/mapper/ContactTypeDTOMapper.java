package com.acorsystem.acrm.contact.type.service.infrastructure.controller.dto.mapper;

import com.acorsystem.acrm.contact.type.service.domain.model.ContactType;
import com.acorsystem.acrm.contact.type.service.infrastructure.controller.dto.request.ContactTypeRequest;
import com.acorsystem.acrm.contact.type.service.infrastructure.controller.dto.response.ContactTypeResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ContactTypeDTOMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "createdUser", expression = "java(\"Christian\")")
    @Mapping(target = "status", expression = "java(true)")
    ContactType toModel(ContactTypeRequest request);

    ContactTypeResponse toResponse(ContactType model);

}
