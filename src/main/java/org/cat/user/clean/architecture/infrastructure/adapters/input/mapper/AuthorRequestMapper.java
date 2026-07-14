package org.cat.user.clean.architecture.infrastructure.adapters.input.mapper;

import org.cat.user.clean.architecture.domain.model.Author;
import org.cat.user.clean.architecture.infrastructure.adapters.input.dto.AuthorRequest;
import org.cat.user.clean.architecture.infrastructure.adapters.input.dto.AuthorResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthorRequestMapper {
    AuthorRequestMapper INSTANCE = Mappers.getMapper(AuthorRequestMapper.class);

    Author toAuthor(AuthorRequest authorRequest);

    AuthorResponse toAuthorResponse(Author author);
}
