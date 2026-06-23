package az.myapp.redisdemo.dto.response;
import az.myapp.redisdemo.dao.enums.Genre;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookResponseDto {
    Long id;
    String name;
    Genre genre;
    String writer;
}
