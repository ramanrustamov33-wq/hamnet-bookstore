package az.edu.itbrains.hamnet.dtos.category;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryCreateDto {
    private String categoryName;
    private String imageUrl;
    private  boolean isPinned;
}
