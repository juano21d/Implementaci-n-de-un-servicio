package org.cat.user.clean.architecture.infrastructure.adapters.output.mapper;

import org.cat.user.clean.architecture.domain.model.Book;
import org.cat.user.clean.architecture.infrastructure.adapters.output.BookEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BookEntityMapper {

    BookEntityMapper INSTANCE = Mappers.getMapper(BookEntityMapper.class);

    @Mapping(target = "author", ignore = true)
    BookEntity toBookEntity(Book book);

    @Mapping(source = "author.id", target = "authorId")
    Book toBook(BookEntity bookEntity);
}
