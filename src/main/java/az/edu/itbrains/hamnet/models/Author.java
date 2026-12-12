package az.edu.itbrains.hamnet.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String authorName;
    private String slug;
    private String biography;
    private String imageUrl;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<Product> products;

}
