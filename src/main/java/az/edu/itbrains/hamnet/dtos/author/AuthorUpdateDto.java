package az.edu.itbrains.hamnet.dtos.author;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuthorUpdateDto {
    private String authorName;
    private String biography;
    private String imageUrl;
}
