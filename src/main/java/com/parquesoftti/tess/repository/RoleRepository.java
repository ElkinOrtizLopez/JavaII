package com.parquesoftti.tess.repository;

import com.parquesoftti.tess.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    Role findByName(String name);
    Optional<Role> findByDescription(String description);
}
