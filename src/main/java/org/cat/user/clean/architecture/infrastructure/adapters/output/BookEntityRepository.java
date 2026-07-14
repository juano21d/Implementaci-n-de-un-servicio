package org.cat.user.clean.architecture.infrastructure.adapters.output;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BookEntityRepository extends JpaRepository<BookEntity, UUID> {

    List<BookEntity> findByAuthor_Id(UUID authorId);

}
