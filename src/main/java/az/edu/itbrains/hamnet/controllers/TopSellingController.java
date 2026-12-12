package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class TopSellingController {
    private final ProductService productService;

    @GetMapping("/top-selling")
    public String getTopSellingPage(Model model) {
        model.addAttribute("topSellingProducts", productService.getTopSellingProducts());
        return "top-selling";
    }
}
