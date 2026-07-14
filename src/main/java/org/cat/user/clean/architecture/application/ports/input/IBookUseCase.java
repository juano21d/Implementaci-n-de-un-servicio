package org.cat.user.clean.architecture.application.ports.input;

import org.cat.user.clean.architecture.domain.model.Book;

public interface IBookUseCase {
    Book create(Book book);
}