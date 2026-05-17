package org.example.tournamentbracketservice.service;

import lombok.RequiredArgsConstructor;
import org.example.tournamentbracketservice.entity.Role;
import org.example.tournamentbracketservice.entity.RoleName;
import org.example.tournamentbracketservice.repository.RoleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;

    public Role getRoleByName(RoleName roleName) {
        return roleRepository.findByName(roleName);
    }
}
