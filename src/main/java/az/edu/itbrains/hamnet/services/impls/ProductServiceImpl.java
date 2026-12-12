package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.dtos.category.CategoryPinnedDto;
import az.edu.itbrains.hamnet.dtos.product.*;
import az.edu.itbrains.hamnet.helpers.SeoHelper;
import az.edu.itbrains.hamnet.models.*;
import az.edu.itbrains.hamnet.repositories.CategoryRepository;
import az.edu.itbrains.hamnet.repositories.PhotoRepository;
import az.edu.itbrains.hamnet.repositories.ProductRepository;
import az.edu.itbrains.hamnet.services.AuthorService;
import az.edu.itbrains.hamnet.services.CategoryService;
import az.edu.itbrains.hamnet.services.LanguageService;
import az.edu.itbrains.hamnet.services.ProductService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final CategoryService categoryService;
    private final PhotoRepository photoRepository;
    private final AuthorService authorService;
    private final LanguageService languageService;

    @Override
    public boolean createProduct(ProductCreateDto productCreate) {

        Category category= categoryService.getCategoryById(productCreate.getCategoryId());
        String slug = SeoHelper.createSeoUrl(productCreate.getName());
        Product product = new Product();
        product.setName(productCreate.getName());

        product.setPrice(productCreate.getPrice()!= null ? productCreate.getPrice() : BigDecimal.ZERO);
        product.setDiscount(productCreate.getDiscount() != null ? productCreate.getDiscount() : BigDecimal.ZERO);
        product.setCategory(category);
        product.setSlug(slug);
        product.setDescription(productCreate.getDescription());
        product.setQuantity(productCreate.getQuantity());
        product.setShortDescription(productCreate.getShortDescription());
        product.setCashbackPercent(productCreate.getCashbackPercent());
        product.setAvailable(productCreate.isAvailable());
        product.setPageCount(productCreate.getPageCount());

        Author author = authorService.getAuthorById(productCreate.getAuthorId());
        product.setAuthor(author);
        product.setAuthorName(author.getAuthorName());
        if (productCreate.getLanguageId() != null) {
            Language language = languageService.getLanguageById(productCreate.getLanguageId());
            product.setLanguage(language);
        }
        productRepository.save(product);

        if (productCreate.getPhotoUrl() != null && !productCreate.getPhotoUrl().isEmpty()) {
            Photo photo = new Photo();
            photo.setUrl(productCreate.getPhotoUrl());
            photo.setProduct(product); // Çox vacibdir
            photoRepository.save(photo);
        }

        return true;
    }

    @Override
    public boolean updateProduct(Long id, ProductUpdateDto productUpdate) {

        Category category= categoryService.getCategoryById(productUpdate.getCategoryId());
        String slug = SeoHelper.createSeoUrl(productUpdate.getName());
        Product product = productRepository.findById(id).orElseThrow();
        product.setName(productUpdate.getName());

        product.setPrice(productUpdate.getPrice());
        product.setDiscount(productUpdate.getDiscount() != null ? productUpdate.getDiscount() : BigDecimal.ZERO);
        product.setCategory(category);
        product.setSlug(slug);
        product.setDescription(productUpdate.getDescription());
        product.setQuantity(productUpdate.getQuantity());
        product.setShortDescription(productUpdate.getShortDescription());
        product.setCashbackPercent(productUpdate.getCashbackPercent());
        product.setAvailable(productUpdate.isAvailable());
        product.setPageCount(productUpdate.getPageCount());

        Author author = authorService.getAuthorById(productUpdate.getAuthorId());
        product.setAuthor(author);
        product.setAuthorName(author.getAuthorName());
        if (productUpdate.getLanguageId() != null) {
            Language language = languageService.getLanguageById(productUpdate.getLanguageId());
            product.setLanguage(language);
        }

        productRepository.save(product);

        if (productUpdate.getPhotoUrl() != null) {
            if (product.getPhotos().isEmpty()) {
                Photo photo = new Photo();
                photo.setUrl(productUpdate.getPhotoUrl());
                photo.setProduct(product);
                photoRepository.save(photo);
            } else {
                product.getPhotos().get(0).setUrl(productUpdate.getPhotoUrl());
                photoRepository.save(product.getPhotos().get(0));
            }
        }


        return true;
    }

    @Override
    public List<ProductDashboardDto> getDashBoardProducts() {
        List<Product> productList = productRepository.findAll();

        if (productList.isEmpty()) {
            return List.of();
        }

        return productList.stream().map(product -> {
            ProductDashboardDto dto = modelMapper.map(product, ProductDashboardDto.class);

            if (product.getPhotos() != null && !product.getPhotos().isEmpty()) {
                dto.setPhotoUrl(product.getPhotos().get(0).getUrl());
            } else {
                dto.setPhotoUrl("/images/default-product.png");
            }

            return dto;
        }).toList();
    }

    @Override
    public ProductUpdateDto getUpdatedProduct(Long id) {
        Product product = productRepository.findById(id).orElseThrow();

        ProductUpdateDto dto = modelMapper.map(product, ProductUpdateDto.class);

        if (product.getPhotos() != null && !product.getPhotos().isEmpty()) {
            dto.setPhotoUrl(product.getPhotos().get(0).getUrl());
        }
        if (product.getAuthor() != null) {
            dto.setAuthorId(product.getAuthor().getId());
        }

        if (product.getLanguage() != null) {
            dto.setLanguageId(product.getLanguage().getId());
        }
        return dto;
    }

    @Override
    public Product getProductById(Long productId) {

        return productRepository.findById(productId).orElseThrow();
    }

    @Override
    public List<ProductPinnedDto> getPinnedProducts() {
        List<ProductPinnedDto> productPinnedDtoList = productRepository.getPinnedProducts();


        return productPinnedDtoList;
    }


    @Override
    public ProductDetailDto getProductBySlug(String slug) {
        Product product = productRepository.findBySlug(slug);

        if (product == null) {
            return null;
        }

        long currentCount = (product.getViewCount() == null) ? 0L : product.getViewCount();
        product.setViewCount(currentCount + 1);

        ProductDetailDto dto = modelMapper.map(product, ProductDetailDto.class);


        if (product.getPhotos() != null && !product.getPhotos().isEmpty()) {
            dto.setPhotoUrl(product.getPhotos().get(0).getUrl());
        } else {
            dto.setPhotoUrl("/images/default-book.png");
        }
        if (product.getAuthor() != null) {
            dto.setAuthorId(product.getAuthor().getId());
        }
        dto.setAvailable(product.isAvailable());
        return dto;
    }
    @Override
    public List<ProductBestsellerDto> getBestsellerProducts() {

        List<Product> productList = productRepository.findTop10ByOrderByViewCountDesc();
        if(!productList.isEmpty()){
           List<ProductBestsellerDto> productBestsellerDtos = new ArrayList<>();
           for(Product product : productList){
               ProductBestsellerDto productBestsellerDto = modelMapper.map(product, ProductBestsellerDto.class);
               productBestsellerDto.setPhotoUrl(product.getPhotos().get(0).getUrl());
               productBestsellerDtos.add(productBestsellerDto);
           }


            return  productBestsellerDtos;
        }

        return List.of();
    }
    @Override
    public List<ProductTopDto> getTopSellingProducts() {

        List<Product> productList = productRepository.findTop10ByOrderBySoldCountDesc();
        if (!productList.isEmpty()) {
            List<ProductTopDto> productTopDtos = new ArrayList<>();
            for (Product product : productList) {
                ProductTopDto productTopDto = modelMapper.map(product, ProductTopDto.class);
                productTopDto.setPhotoUrl(product.getPhotos().get(0).getUrl());
                productTopDtos.add(productTopDto);
            }

            return productTopDtos;
        }

        return List.of();
    }

    @Override
    public List<ProductDto> getProductsByCategorySlug(String slug) {
        List<Product> products = productRepository.findByCategorySlug(slug);

        return products.stream().map(product -> {
            ProductDto dto = modelMapper.map(product, ProductDto.class);
            if (product.getPhotos() != null && !product.getPhotos().isEmpty()) {
                dto.setPhotoUrl(product.getPhotos().get(0).getUrl());
            } else {
                dto.setPhotoUrl("/images/default-book.png");
            }
            return dto;
        }).toList();
    }

    @Override
    public boolean deleteProduct(Long id) {
        try {
            productRepository.deleteById(id);
            productRepository.flush();
            return true;
        } catch (DataIntegrityViolationException e) {
            return false;
        }
    }



    @Override
    public List<ProductDto> searchProducts(String query) {
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }

        List<Product> products = productRepository.searchProducts(query.trim());

        return products.stream().map(product -> {
            ProductDto dto = modelMapper.map(product, ProductDto.class);
            if (product.getPhotos() != null && !product.getPhotos().isEmpty()) {
                dto.setPhotoUrl(product.getPhotos().get(0).getUrl());
            } else {
                dto.setPhotoUrl("/images/default-book.png");
            }
            if (product.getCategory() != null) {
                dto.setCategoryName(product.getCategory().getName());
            }
            return dto;
        }).toList();
    }




    @Override
    public List<ProductDto> getProductsByCategorySlugFiltered(String slug, List<Long> languageIds, Boolean available, BigDecimal minPrice, BigDecimal maxPrice) {
        List<Product> products = productRepository.findByCategorySlug(slug);

        return products.stream()
                .filter(product -> languageIds == null || languageIds.isEmpty()
                        || (product.getLanguage() != null && languageIds.contains(product.getLanguage().getId())))
                .filter(product -> available == null || !available || product.isAvailable())
                .filter(product -> {
                    BigDecimal effectivePrice = (product.getDiscount() != null && product.getDiscount().compareTo(BigDecimal.ZERO) > 0)
                            ? product.getDiscount() : product.getPrice();
                    if (effectivePrice == null) return true;
                    boolean aboveMin = minPrice == null || effectivePrice.compareTo(minPrice) >= 0;
                    boolean belowMax = maxPrice == null || effectivePrice.compareTo(maxPrice) <= 0;
                    return aboveMin && belowMax;
                })
                .map(product -> {
                    ProductDto dto = modelMapper.map(product, ProductDto.class);
                    if (product.getPhotos() != null && !product.getPhotos().isEmpty()) {
                        dto.setPhotoUrl(product.getPhotos().get(0).getUrl());
                    } else {
                        dto.setPhotoUrl("/images/default-book.png");
                    }
                    if (product.getCategory() != null) {
                        dto.setCategoryName(product.getCategory().getName());
                    }
                    if (product.getLanguage() != null) {
                        dto.setLanguageId(product.getLanguage().getId());
                    }
                    dto.setAvailable(product.isAvailable());
                    return dto;
                })
                .toList();
    }
}
