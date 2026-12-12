package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.dtos.product.ProductPinnedDto;
import az.edu.itbrains.hamnet.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query(nativeQuery = true, value = "SELECT * FROM product_pinned_list")
    List<ProductPinnedDto> getPinnedProducts();

     Product findBySlug(String slug);


     List<Product> findTop10ByOrderByViewCountDesc();
    List<Product> findTop10ByOrderBySoldCountDesc();


    List<Product> findByCategorySlug(String slug);
    List<Product> findByAuthor_Id(Long authorId);




    @Query("SELECT p FROM Product p WHERE " +
            "LOWER(p.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(p.authorName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(p.category.name) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Product> searchProducts(@Param("query") String query);
}
