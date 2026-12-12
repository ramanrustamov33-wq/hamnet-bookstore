package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.dtos.product.ProductDto;
import az.edu.itbrains.hamnet.models.Language;
import az.edu.itbrains.hamnet.services.LanguageService;
import az.edu.itbrains.hamnet.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class CatalogController {
    private final ProductService productService;
    private final LanguageService languageService;

    @GetMapping("/category/{slug}")
    public String getCategoryProducts(
            @PathVariable String slug,
            @RequestParam(required = false) List<Long> languageIds,
            @RequestParam(required = false) Boolean available,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            Model model) {

        List<ProductDto> products = productService.getProductsByCategorySlugFiltered(slug, languageIds, available, minPrice, maxPrice);
        List<Language> languages = languageService.getAllLanguages();

        model.addAttribute("products", products);
        model.addAttribute("languages", languages);
        model.addAttribute("selectedLanguageIds", languageIds != null ? languageIds : List.of());
        model.addAttribute("selectedAvailable", available != null && available);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("categorySlug", slug);

        String readableName = slug.replace("-", " ");
        model.addAttribute("categoryName", readableName.substring(0, 1).toUpperCase() + readableName.substring(1));

        return "category-products";
    }
}
