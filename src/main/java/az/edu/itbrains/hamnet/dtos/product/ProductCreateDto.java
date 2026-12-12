package az.edu.itbrains.hamnet.dtos.product;

import az.edu.itbrains.hamnet.dtos.category.CategoryDto;
import az.edu.itbrains.hamnet.models.Category;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductCreateDto {

    private String name;

    private BigDecimal price;

    private BigDecimal discount;

    private String description;
    private String shortDescription;

    private int quantity;

    private double cashbackPercent;



    private Long categoryId;

    private boolean available;
    private  String authorName;
    private Long authorId;
    private String photoUrl;
    private int pageCount;
    private Long languageId;



}
