package com.cricinfo.service.crud;

import com.cricinfo.cache.RoleCache;
import com.cricinfo.model.request.RoleRequest;
import com.cricinfo.model.response.RoleDetailResponse;
import com.cricinfo.entity.Role;
import com.cricinfo.helper.RoleHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoleService {

    private final RoleHelper roleHelper;
    private final RoleCache roleCache;

    public ResponseEntity<?> getRoleDetailById(Long roleId) {
        Role role = roleHelper.getRoleIfValid(roleId);
        RoleDetailResponse response = RoleDetailResponse.builder()
                .id(role.getId())
                .name(role.getRoleName())
                .build();
        log.info("Fetched role details for ID: {}", roleId);
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<?> insertRole(RoleRequest roleRequest) {
        Role role = new Role();
        role.setRoleName(roleRequest.getRoleName());
        roleCache.updateRoleMap(role); // Saves to DB + updates cache
        log.info("Created new role with name: {}", roleRequest.getRoleName());
        return ResponseEntity.ok("Role created successfully with ID: " + role.getId());
    }

    public ResponseEntity<?> updateRole(Long roleId, RoleRequest roleRequest) {
        Role role = roleHelper.getRoleIfValid(roleId);
        role.setRoleName(roleRequest.getRoleName());
        roleCache.updateRoleMap(role); // Updates DB + cache
        log.info("Updated role with ID: {} and new name: {}", roleId, roleRequest.getRoleName());
        return ResponseEntity.ok("Role updated successfully for ID: " + roleId);
    }

    public ResponseEntity<String> deleteRole(Long roleId) {
        roleHelper.getRoleIfValid(roleId); // check existence
        roleCache.removeRoleById(roleId.longValue());
        return ResponseEntity.ok("Role deleted successfully for ID: " + roleId);
    }
}
