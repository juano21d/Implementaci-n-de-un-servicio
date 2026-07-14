package org.cat.user.clean.architecture.application.ports.output;

import org.cat.user.clean.architecture.domain.model.Book;

import java.util.List;
import java.util.UUID;

public interface BookPort {

    Book create(Book book);

    List<Book> findByAuthorId(UUID authorId);

}