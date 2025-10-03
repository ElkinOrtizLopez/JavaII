package com.parquesoftti.tess.service;

import com.parquesoftti.tess.model.Role;

import java.util.List;
import java.util.Optional;

public interface RolesService {
    List<Role> getAllRoles();
    Optional<Role> getRole(Long id);
    Role saveRole(Role role);
    void deleteRole(Long id);
    Role updateRole(Role role, Long id);
    Optional<Role> findByDescription(String description);
}
