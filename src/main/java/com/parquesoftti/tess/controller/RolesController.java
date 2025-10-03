package com.parquesoftti.tess.controller;


import com.parquesoftti.tess.model.Role;
import com.parquesoftti.tess.service.RolesService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;

@Tag(name = "Roles", description = "Roles Controller")
@RestController
@RequestMapping("/api/roles")
public class RolesController {

    private final RolesService rolesService;

    public RolesController(RolesService rolesService) {
        this.rolesService = rolesService;
    }

    @GetMapping
    List<Role> getAllRoles(){
        return rolesService.getAllRoles();
    }

    @GetMapping("/{id}")
    Optional<Role> getRole(@PathVariable Long id){
        return rolesService.getRole( id);
    }

    @PostMapping()
    Role saveRole(@RequestBody Role role){
        return rolesService.saveRole(role);
    }

    @PutMapping("/{id}")
    Role updateRole(@RequestBody Role role, @PathVariable Long id){
        return rolesService.updateRole(role,id);
    }


    @DeleteMapping("/{id}")
    void deleteRole(@PathVariable Long id){
        rolesService.deleteRole(id);
    }

    @GetMapping("/find-by-description")
    Optional<Role> findByDescription(@RequestParam String description){
        return rolesService.findByDescription(description);
    }
}
