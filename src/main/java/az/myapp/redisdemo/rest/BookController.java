package az.myapp.redisdemo.rest;

import az.myapp.redisdemo.dto.request.BookRequestDto;
import az.myapp.redisdemo.dto.response.BookResponseDto;
import az.myapp.redisdemo.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/book")
@RequiredArgsConstructor
public class BookController {
    private final BookService service;

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getBooks() {
        return ResponseEntity.ok(service.getBooks());
    }

    @PostMapping
    public void addBook(@Valid @RequestBody BookRequestDto dto) {
        service.addBook(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBook(@PathVariable Long id) {
        return ResponseEntity.ok(service.getBook(id));
    }
}
