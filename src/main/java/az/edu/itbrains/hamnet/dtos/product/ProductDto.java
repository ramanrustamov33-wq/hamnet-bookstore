package az.edu.itbrains.hamnet.dtos.product;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDto {
    private Long id;
    private String name;
    private String authorName;
    private BigDecimal price;
    private String slug;
    private BigDecimal discount;
    private String photoUrl;
    private String categoryName;

    private int pageCount;
    private Long languageId;
    private boolean available;


}