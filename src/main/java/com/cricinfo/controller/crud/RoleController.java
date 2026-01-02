package com.cricinfo.controller.crud;

import com.cricinfo.model.request.RoleRequest;
import com.cricinfo.service.crud.RoleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/role")
@RequiredArgsConstructor
@Slf4j
public class RoleController {

    private final RoleService roleService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getRoleDetailById(@PathVariable Long id) {
        log.info("Fetching role details for ID: {}", id);
        return roleService.getRoleDetailById(id);
    }

    @PostMapping
    public ResponseEntity<?> createRole(@RequestBody RoleRequest roleRequest) {
        log.info("Creating role: {}", roleRequest.getRoleName());
        return roleService.insertRole(roleRequest);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRole(@PathVariable Long id, @RequestBody RoleRequest roleRequest) {
        log.info("Updating role ID {} with name {}", id, roleRequest.getRoleName());
        return roleService.updateRole(id, roleRequest);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRole(@PathVariable Long id) {
        log.info("Deleting role with ID: {}", id);
        return roleService.deleteRole(id);
    }
}
