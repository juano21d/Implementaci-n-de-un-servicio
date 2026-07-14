package org.cat.user.clean.architecture.infrastructure.adapters.output;

import org.cat.user.clean.architecture.application.ports.output.BookPort;
import org.cat.user.clean.architecture.domain.model.Book;
import org.cat.user.clean.architecture.infrastructure.adapters.output.mapper.BookEntityMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class BookAdapter implements BookPort {

    private final BookEntityRepository repository;
    private final AuthorEntityRepository authorRepository;

    public BookAdapter(BookEntityRepository repository, AuthorEntityRepository authorRepository) {
        this.repository = repository;
        this.authorRepository = authorRepository;
    }

    @Override
    public Book create(Book book) {
        AuthorEntity author = authorRepository.findById(book.getAuthorId())
                .orElseThrow(() -> new IllegalArgumentException("Author not found: " + book.getAuthorId()));

        BookEntity bookEntity = BookEntityMapper.INSTANCE.toBookEntity(book);
        bookEntity.setAuthor(author);

        BookEntity saved = repository.save(bookEntity);
        return BookEntityMapper.INSTANCE.toBook(saved);
    }

    @Override
    public List<Book> findByAuthorId(UUID authorId) {
        List<BookEntity> bookEntities = repository.findByAuthor_Id(authorId);
        return bookEntities.stream()
                .map(BookEntityMapper.INSTANCE::toBook)
                .toList();
    }
}
