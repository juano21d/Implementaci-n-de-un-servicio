package org.cat.user.clean.architecture.infrastructure.adapters.output.mapper;

import org.cat.user.clean.architecture.domain.model.Author;
import org.cat.user.clean.architecture.infrastructure.adapters.output.AuthorEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthorEntityMapper {

    AuthorEntityMapper INSTANCE = Mappers.getMapper(AuthorEntityMapper.class);

    AuthorEntity toAuthorEntity(Author author);

    Author toAuthor(AuthorEntity authorEntity);
}
