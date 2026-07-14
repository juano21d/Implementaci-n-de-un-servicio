package org.cat.user.clean.architecture.application.ports.input;

import org.cat.user.clean.architecture.domain.model.Author;
import org.cat.user.clean.architecture.domain.model.Book;

import java.util.List;

public interface IAuthorUseCase {
    Author create(Author author);
    List<Book> findBooksByNameAndYear(String name, Integer year);
}