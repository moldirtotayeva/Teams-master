package org.example.tournamentbracketservice.repository;

import org.example.tournamentbracketservice.entity.Role;
import org.example.tournamentbracketservice.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Role findByName(RoleName roleName);
}
