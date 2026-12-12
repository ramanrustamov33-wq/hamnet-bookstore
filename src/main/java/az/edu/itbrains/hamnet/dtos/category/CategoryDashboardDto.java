package az.edu.itbrains.hamnet.dtos.category;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDashboardDto {
    private Long id;
    private String name;
    private String slug;
    private String imageUrl;
    private  boolean isPinned;


}
