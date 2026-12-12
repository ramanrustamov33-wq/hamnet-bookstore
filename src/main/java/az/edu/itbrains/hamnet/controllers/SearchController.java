package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.dtos.product.ProductDto;
import az.edu.itbrains.hamnet.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class SearchController {

    private final ProductService productService;

    @GetMapping("/search")
    public String search(@RequestParam(required = false) String q, Model model) {
        List<ProductDto> products = productService.searchProducts(q);

        model.addAttribute("products", products);
        model.addAttribute("query", q);

        return "search/search-results";
    }
}
