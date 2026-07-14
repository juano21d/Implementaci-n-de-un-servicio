package org.cat.user.clean.architecture.infrastructure.adapters.input;

import org.cat.user.clean.architecture.application.ports.input.IBookUseCase;
import org.cat.user.clean.architecture.domain.model.Book;
import org.cat.user.clean.architecture.infrastructure.adapters.input.dto.BookRequest;
import org.cat.user.clean.architecture.infrastructure.adapters.input.dto.BookResponse;
import org.cat.user.clean.architecture.infrastructure.adapters.input.mapper.BookRequestMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/books")
public class BookController {

    private final IBookUseCase bookUseCase;

    public BookController(IBookUseCase bookUseCase) {
        this.bookUseCase = bookUseCase;
    }

    @PostMapping
    public ResponseEntity<BookResponse> create(@RequestBody BookRequest request) {
        Book book = bookUseCase.create(
                BookRequestMapper.INSTANCE.toBook(request)
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(BookRequestMapper.INSTANCE.toBookResponse(book));
    }
}
