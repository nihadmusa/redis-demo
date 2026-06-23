package az.myapp.redisdemo.dto.request;

import az.myapp.redisdemo.dao.enums.Genre;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Validated
public class BookRequestDto {
    @NotBlank(message = "book's name cannot be empty")
    String name;

    Genre genre;

    @NotBlank(message = "writer's name cannot be empty")
    String writer;
}
