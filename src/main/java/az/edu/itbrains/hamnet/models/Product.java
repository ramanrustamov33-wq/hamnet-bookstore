package az.edu.itbrains.hamnet.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(name="price", precision=10, scale=2)
    private BigDecimal price;
    @Column(name="discount", precision =10, scale = 2)
    private BigDecimal discount;

    private String description;
    private String shortDescription;
    private int pageCount;
    private int quantity;
    private boolean isStock;
    private boolean isNew;
    private double cashbackPercent;
    @Column(unique = true)
    private String slug;
    @ManyToOne
    private Category category;

    private boolean available;

    private String authorName;

    private String specification;




    @Column(name = "is_best_seller", columnDefinition = "boolean default false")
    private boolean isBestseller;
    @Column(name = "view_count", nullable = false)
    private Long viewCount = 0L;

    @Column(name = "sold_count", nullable = false)
    private Long soldCount = 0L;


    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Photo> photos = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comment> comments = new ArrayList<>();



    @ManyToOne
    @JoinColumn(name = "language_id")
    private Language language;
}
