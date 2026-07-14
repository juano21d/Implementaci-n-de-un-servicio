package org.cat.user.clean.architecture.infrastructure.adapters.output;

import org.cat.user.clean.architecture.application.ports.output.AuthorPort;
import org.cat.user.clean.architecture.domain.model.Author;
import org.cat.user.clean.architecture.infrastructure.adapters.output.mapper.AuthorEntityMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuthorAdapter implements AuthorPort {

    private final AuthorEntityRepository repository;

    public AuthorAdapter(AuthorEntityRepository repository) {
        this.repository = repository;
    }

    @Override
    public Author create(Author author) {
        AuthorEntity authorEntity = repository.save(
                AuthorEntityMapper.INSTANCE.toAuthorEntity(author)
        );
        return AuthorEntityMapper.INSTANCE.toAuthor(authorEntity);
    }

    @Override
    public Optional<Author> findByName(String name) {
        return repository.findByNameIgnoreCase(name)
                .map(AuthorEntityMapper.INSTANCE::toAuthor);
    }
}
