package az.edu.itbrains.hamnet.dtos.product;

import az.edu.itbrains.hamnet.models.Comment;
import az.edu.itbrains.hamnet.models.Language;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDetailDto {
    private Long id;
    private String name;
    private String authorName;
    private String slug;
    private String description;
    private String shortDescription;
    private BigDecimal price;
    private BigDecimal discount;
    private String specification;
    public String photoUrl;
    public int pageCount;
    private Long authorId;
    private Language language;
    private List<Comment> comments;
    private boolean available;


}
