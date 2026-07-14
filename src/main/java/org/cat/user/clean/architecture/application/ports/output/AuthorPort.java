package org.cat.user.clean.architecture.application.ports.output;

import org.cat.user.clean.architecture.domain.model.Author;

import java.util.Optional;

public interface AuthorPort {

    Author create(Author author);

    Optional<Author> findByName(String name);

}