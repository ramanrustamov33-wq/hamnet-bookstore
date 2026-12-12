package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.dtos.category.CategoryPinnedDto;
import az.edu.itbrains.hamnet.dtos.product.ProductBestsellerDto;
import az.edu.itbrains.hamnet.dtos.product.ProductPinnedDto;
import az.edu.itbrains.hamnet.services.BannerService;
import az.edu.itbrains.hamnet.services.BlogService;
import az.edu.itbrains.hamnet.services.CategoryService;
import az.edu.itbrains.hamnet.services.ProductService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final CategoryService categoryService;
    private final ProductService productService;
    private final BannerService bannerService;
    private final BlogService blogService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());

        model.addAttribute("pinnedCategories", categoryService.getPinnedCategories());
        model.addAttribute("pinnedProducts", productService.getPinnedProducts());
        model.addAttribute("bestsellerProducts", productService.getBestsellerProducts());
        model.addAttribute("banners", bannerService.getAllBanners());
        model.addAttribute("blogs", blogService.getAllBlogs());

        return "index";
    }


}
