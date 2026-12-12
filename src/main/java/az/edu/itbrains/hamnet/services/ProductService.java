package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.dtos.category.CategoryCreateDto;
import az.edu.itbrains.hamnet.dtos.category.CategoryDashboardDto;
import az.edu.itbrains.hamnet.dtos.category.CategoryUpdateDto;
import az.edu.itbrains.hamnet.dtos.product.*;
import az.edu.itbrains.hamnet.models.Product;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {
    boolean createProduct(ProductCreateDto productCreate);
    boolean updateProduct(Long id, ProductUpdateDto productUpdate);
    List<ProductDashboardDto> getDashBoardProducts();

    ProductUpdateDto getUpdatedProduct(Long id);

    Product getProductById(Long productId);

    List<ProductPinnedDto> getPinnedProducts();

    ProductDetailDto getProductBySlug(String slug);

    List<ProductBestsellerDto> getBestsellerProducts();
    List<ProductTopDto> getTopSellingProducts();

    List<ProductDto> getProductsByCategorySlug(String slug);


    boolean deleteProduct(Long id);



    List<ProductDto> searchProducts(String query);


    List<ProductDto> getProductsByCategorySlugFiltered(String slug, List<Long> languageIds, Boolean available, BigDecimal minPrice, BigDecimal maxPrice);
}
