package com.parquesoftti.tess.service;


import com.parquesoftti.tess.model.Role;
import com.parquesoftti.tess.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Optional;

@Service
public class RolesServiceImpl implements RolesService {

    private final RoleRepository roleRepository;

    public RolesServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Optional<Role> getRole(Long id) {

        if(id == null || id == 0){
            return Optional.empty();
        }
        return roleRepository.findById(id);
    }

    @Override
    public Role saveRole(Role role) {
        if(role == null) {
            return null;
        }

        if(role.getName() == null || role.getName().isEmpty() ){
            return null;
        }

        if(role.getDescription() == null || role.getDescription().isEmpty() ){
            return null;
        }

        return roleRepository.save(role);
    }

    @Override
    public void deleteRole(Long id) {
        if (id != null && id != 0){
            roleRepository.deleteById(id);
        }
    }

    @Override
    public Role updateRole(Role role, Long id) {

        if(role == null || id == null ){
            return null;
        }

        Role usuario = getRole(id).orElse(null);

        if(usuario != null){
            usuario.setName(role.getName());
            usuario.setDescription(role.getDescription());
            return saveRole(usuario);
        }else {
            return null;
        }
    }

    @Override
    public Optional<Role> findByDescription(String description) {
        return roleRepository.findByDescription(description);
    }


}
