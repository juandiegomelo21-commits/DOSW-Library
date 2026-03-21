package edu.eci.dosw.library.mapper;

import edu.eci.dosw.library.dto.BookRequestDTO;
import edu.eci.dosw.library.dto.BookResponseDTO;
import edu.eci.dosw.library.model.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public Book toModel(BookRequestDTO dto) {
        Book book = new Book();
        book.setId(dto.getId());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setAvailable(true);
        return book;
    }

    public BookResponseDTO toDTO(Book book, int availableCopies) {
        BookResponseDTO dto = new BookResponseDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setAvailable(book.isAvailable());
        dto.setAvailableCopies(availableCopies);
        return dto;
    }
}