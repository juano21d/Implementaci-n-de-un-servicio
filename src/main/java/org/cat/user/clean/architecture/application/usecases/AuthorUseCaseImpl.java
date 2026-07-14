package org.cat.user.clean.architecture.application.usecases;

import org.cat.user.clean.architecture.application.ports.input.IAuthorUseCase;
import org.cat.user.clean.architecture.application.ports.output.AuthorPort;
import org.cat.user.clean.architecture.application.ports.output.BookPort;
import org.cat.user.clean.architecture.domain.model.Author;
import org.cat.user.clean.architecture.domain.model.Book;
import org.cat.user.clean.architecture.domain.service.BookService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class AuthorUseCaseImpl implements IAuthorUseCase {

    private final AuthorPort authorPort;
    private final BookPort bookPort;

    public AuthorUseCaseImpl(AuthorPort authorPort, BookPort bookPort) {
        this.authorPort = authorPort;
        this.bookPort = bookPort;
    }

    @Override
    public Author create(Author author) {
        if (authorPort.findByName(author.getName()).isPresent()) {
            throw new IllegalArgumentException("Author already exists: " + author.getName());
        }
        return authorPort.create(author);
    }

    @Override
    public List<Book> findBooksByNameAndYear(String name, Integer year) {
        Optional<Author> author = authorPort.findByName(name);
        if (author.isEmpty()) {
            return List.of();
        }
        List<Book> books = bookPort.findByAuthorId(author.get().getId());
        return BookService.filterByYear(books, year);
    }
}