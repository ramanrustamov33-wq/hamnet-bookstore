package az.edu.itbrains.hamnet.dtos.product;

import az.edu.itbrains.hamnet.dtos.category.CategoryDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductTopDto {
    private Long id;
    private String slug;
    private String name;
    private CategoryDto category;
    private BigDecimal price;
    private BigDecimal discount;
    private String authorName;
    private String photoUrl;
    private String categorySlug;
}
