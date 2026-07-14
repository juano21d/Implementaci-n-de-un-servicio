package org.cat.user.clean.architecture.infrastructure.adapters.input.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookResponse {
    private UUID id;
    private String title;
    private Integer year;
    private UUID authorId;
}
