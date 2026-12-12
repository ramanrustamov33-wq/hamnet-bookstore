package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.dtos.product.ProductDetailDto;
import az.edu.itbrains.hamnet.services.CategoryService;
import az.edu.itbrains.hamnet.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class ShopController {
    private final CategoryService categoryService;
    private final ProductService productService;

    @GetMapping("/{category}/{slug}")
    public String detail(@PathVariable String category, @PathVariable String slug, Model model) {

        ProductDetailDto productDetailDto = productService.getProductBySlug(slug);

        if (productDetailDto == null) {
            return "redirect:/404";
        }

        model.addAttribute("product", productDetailDto);
        return "shop/detail";
    }
}
