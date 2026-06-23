package az.myapp.redisdemo.mapper;

import az.myapp.redisdemo.dao.entity.Book;
import az.myapp.redisdemo.dto.request.BookRequestDto;
import az.myapp.redisdemo.dto.response.BookResponseDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BookMapper {
    public BookResponseDto entityToDto(Book book){
        return BookResponseDto.builder()
                .id(book.getId())
                .genre(book.getGenre())
                .name(book.getName())
                .writer(book.getWriter())
                .build();
    }
    public Book dtoToEntity(BookRequestDto requestDto){
        return Book.builder()
                .genre(requestDto.getGenre())
                .writer(requestDto.getWriter())
                .name(requestDto.getName())
                .build();
    }
    public List<BookResponseDto> entityListToDtoList(List<Book> books){
        List<BookResponseDto> dtoList = new ArrayList<>();
        for (Book book : books) {
            dtoList.add(entityToDto(book));
        }
        return dtoList;
    }
}
