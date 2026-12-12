package az.edu.itbrains.hamnet.dtos.product;

import az.edu.itbrains.hamnet.dtos.category.CategoryDto;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductPinnedDto {
    private Long id;
    private String name;
    private String photoUrl;
    private BigDecimal price;
    private BigDecimal discount;
    private String slug;
    private boolean isStock;
    private boolean isNew;
    private String categorySlug;
    private String authorName;



}