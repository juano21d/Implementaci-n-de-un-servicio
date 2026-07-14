package org.cat.user.clean.architecture.infrastructure.adapters.input.mapper;

import org.cat.user.clean.architecture.domain.model.Book;
import org.cat.user.clean.architecture.infrastructure.adapters.input.dto.BookRequest;
import org.cat.user.clean.architecture.infrastructure.adapters.input.dto.BookResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BookRequestMapper {
    BookRequestMapper INSTANCE = Mappers.getMapper(BookRequestMapper.class);

    Book toBook(BookRequest bookRequest);

    BookResponse toBookResponse(Book book);
}
