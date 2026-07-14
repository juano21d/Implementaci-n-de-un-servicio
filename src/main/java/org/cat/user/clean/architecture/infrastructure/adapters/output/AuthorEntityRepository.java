package org.cat.user.clean.architecture.infrastructure.adapters.output;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AuthorEntityRepository extends JpaRepository<AuthorEntity, UUID> {

    Optional<AuthorEntity> findByNameIgnoreCase(String name);

}
