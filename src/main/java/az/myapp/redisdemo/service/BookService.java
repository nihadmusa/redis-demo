package az.myapp.redisdemo.service;
import az.myapp.redisdemo.dao.repository.BookRepository;
import az.myapp.redisdemo.dto.request.BookRequestDto;
import az.myapp.redisdemo.dto.response.BookResponseDto;
import az.myapp.redisdemo.mapper.BookMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {
    private final BookMapper mapper;
    private final BookRepository repository;
    private final RedisTemplate<String, Object> redisTemplate;
    private final String GROUP_KEY = "GROUP:";
    private final String GROUP_LIST = "GROUP_LIST";
    private final ObjectMapper objectMapper;

    public List<BookResponseDto> getBooks() {
        var redisResult = redisTemplate.opsForValue().get(GROUP_LIST);
        if (redisResult != null){
            log.info("books found in redis");
            return objectMapper.convertValue(redisResult, new TypeReference<>(){});
        }
        var dtoList =  mapper.entityListToDtoList(repository.findAll());
        redisTemplate.opsForValue().set(GROUP_LIST, dtoList);
        return dtoList;
    }

    public void addBook(BookRequestDto dto) {
        var result = repository.save(mapper.dtoToEntity(dto));
        redisTemplate.opsForValue().set(GROUP_KEY + result.getId(), dto,  Duration.of(5, ChronoUnit.MINUTES));
        redisTemplate.delete(GROUP_LIST);
    }

    public BookResponseDto getBook(Long id) {
        log.info("get book request received, id: {}", id);
        var redisResult = redisTemplate.opsForValue().get(GROUP_KEY + id);
        if (redisResult != null){
            log.info("book found in redis, id: {}", id);
            return objectMapper.convertValue(redisResult, BookResponseDto.class);
        }
        var book = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("not found"));

        var dto = mapper.entityToDto(book);
        redisTemplate.opsForValue().set(GROUP_KEY + book.getId(), dto, Duration.of(5, ChronoUnit.MINUTES));
        log.info("book loaded from database and cached, id: {}", id);
        return mapper.entityToDto(book);
    }
}




