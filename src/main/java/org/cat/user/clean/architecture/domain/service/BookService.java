package org.cat.user.clean.architecture.domain.service;

import org.cat.user.clean.architecture.domain.model.Book;

import java.util.List;

public class BookService {

    public static List<Book> filterByYear(List<Book> books, Integer year) {
        return books.stream()
                .filter(book -> book.getYear().equals(year))
                .toList();
    }
}