package com.acorsystem.acrm.contact.type.service.infrastructure.persistence.repository;

import com.acorsystem.acrm.contact.type.service.infrastructure.persistence.entity.ContactTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaContactTypeRepository extends JpaRepository<ContactTypeEntity, Long> {

    List<ContactTypeEntity> findByStatusTrue();
    Optional<ContactTypeEntity> findByIdAndStatusTrue(Long id);
    boolean existsByIdAndStatusTrue(Long id);

}
