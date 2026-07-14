package org.cat.user.clean.architecture.application.usecases;

import org.cat.user.clean.architecture.application.ports.input.IBookUseCase;
import org.cat.user.clean.architecture.application.ports.output.BookPort;
import org.cat.user.clean.architecture.domain.model.Book;
import org.springframework.stereotype.Component;

@Component
public class BookUseCaseImpl implements IBookUseCase {

    private final BookPort bookPort;

    public BookUseCaseImpl(BookPort bookPort) {
        this.bookPort = bookPort;
    }

    @Override
    public Book create(Book book) {
        return bookPort.create(book);
    }
}