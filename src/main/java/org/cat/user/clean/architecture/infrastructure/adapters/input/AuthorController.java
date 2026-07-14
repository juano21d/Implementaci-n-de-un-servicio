package org.cat.user.clean.architecture.infrastructure.adapters.input;

import org.cat.user.clean.architecture.application.ports.input.IAuthorUseCase;
import org.cat.user.clean.architecture.domain.model.Author;
import org.cat.user.clean.architecture.domain.model.Book;
import org.cat.user.clean.architecture.infrastructure.adapters.input.dto.AuthorRequest;
import org.cat.user.clean.architecture.infrastructure.adapters.input.dto.AuthorResponse;
import org.cat.user.clean.architecture.infrastructure.adapters.input.dto.BookResponse;
import org.cat.user.clean.architecture.infrastructure.adapters.input.mapper.AuthorRequestMapper;
import org.cat.user.clean.architecture.infrastructure.adapters.input.mapper.BookRequestMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/authors")
public class AuthorController {

    private final IAuthorUseCase authorUseCase;

    public AuthorController(IAuthorUseCase authorUseCase) {
        this.authorUseCase = authorUseCase;
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> create(@RequestBody AuthorRequest request) {
        Author author = authorUseCase.create(
                AuthorRequestMapper.INSTANCE.toAuthor(request)
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(AuthorRequestMapper.INSTANCE.toAuthorResponse(author));
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> findBooksByNameAndYear(@RequestParam String name, @RequestParam Integer year) {
        List<Book> books = authorUseCase.findBooksByNameAndYear(name, year);
        List<BookResponse> booksResponse = books.stream()
                .map(BookRequestMapper.INSTANCE::toBookResponse)
                .toList();
        return ResponseEntity.ok(booksResponse);
    }
}
