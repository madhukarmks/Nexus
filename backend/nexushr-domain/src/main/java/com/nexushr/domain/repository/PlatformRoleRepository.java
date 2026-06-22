package com.nexushr.domain.repository;

import com.nexushr.domain.model.PlatformRole;
import com.nexushr.domain.model.RoleType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlatformRoleRepository extends JpaRepository<PlatformRole, Long> {
    Optional<PlatformRole> findByName(RoleType name);
}

