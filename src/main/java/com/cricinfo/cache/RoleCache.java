package com.cricinfo.cache;

import com.cricinfo.entity.Role;
import com.cricinfo.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@RequiredArgsConstructor
public class RoleCache {

    private final RoleRepository roleRepository;
    private final Map<Long, Role> roleMap = new ConcurrentHashMap<>();

    // Fetch from cache or DB if absent
    public Role getRoleById(Long id) {
        if(!roleMap.containsKey(id) || roleMap.isEmpty())
        {
            preloadAllRoles();
        }
        return roleMap.get(id);
    }

    // Add or update role in cache and DB
    public void updateRoleMap(Role role) {
        roleRepository.save(role);
        roleMap.put(role.getId(), role);
    }

    // Remove role from cache (DB removal should be handled separately if needed)
    public void removeRoleById(Long id) {
        roleMap.remove(id);
    }

    // Clear full cache
    public void clear() {
        roleMap.clear();
    }

    // Optional: preload all roles
    public void preloadAllRoles() {
        roleRepository.findAll().forEach(role -> roleMap.put(role.getId(), role));
    }
}
