package com.cricinfo.helper;

import com.cricinfo.cache.RoleCache;
import com.cricinfo.entity.Role;
import com.cricinfo.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleHelper {

    private final RoleCache roleCache;

    public Role getRoleIfValid(Long roleId) {
        Role role = roleCache.getRoleById(roleId);
        if (role == null) {
            throw new ResourceNotFoundException("Role not found with ID: " + roleId);
        }
        return role;
    }
}
