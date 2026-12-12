
package az.edu.itbrains.hamnet.controllers.admin;

import az.edu.itbrains.hamnet.dtos.category.CategoryDto;
import az.edu.itbrains.hamnet.dtos.product.ProductCreateDto;
import az.edu.itbrains.hamnet.dtos.product.ProductDashboardDto;
import az.edu.itbrains.hamnet.dtos.product.ProductUpdateDto;
import az.edu.itbrains.hamnet.models.Category;
import az.edu.itbrains.hamnet.models.Product;
import az.edu.itbrains.hamnet.services.AuthorService;
import az.edu.itbrains.hamnet.services.CategoryService;
import az.edu.itbrains.hamnet.services.LanguageService;
import az.edu.itbrains.hamnet.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;



@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final AuthorService authorService;
    private final LanguageService languageService;

    @GetMapping("/products")
    public String getAll(Model model){

        List<ProductDashboardDto> productDashboardDtoList = productService.getDashBoardProducts();

        model.addAttribute("products",productDashboardDtoList);

        return "admin/product/index.html";
    }


    @GetMapping("/product/create")
    public String create(Model model){
        List<CategoryDto> categoryDtoList = categoryService.getAllCategories();
        model.addAttribute("categories",categoryDtoList);
        model.addAttribute("authors", authorService.getAllAuthorsForDropdown());
        model.addAttribute("languages", languageService.getAllLanguages());
        return "admin/product/create.html";
    }

    @PostMapping("/product/create")
    public String create(ProductCreateDto productCreate){
        productService.createProduct(productCreate);

        return "redirect:/dashboard/products";
    }



    @GetMapping("/product/update/{id}")
    public String update(@PathVariable Long id, Model model){
        List<CategoryDto> categoryDtoList = categoryService.getAllCategories();
        model.addAttribute("categories",categoryDtoList);
        model.addAttribute("authors", authorService.getAllAuthorsForDropdown());
        model.addAttribute("languages", languageService.getAllLanguages());
        ProductUpdateDto productUpdateDto = productService.getUpdatedProduct(id);
        model.addAttribute("product",productUpdateDto);
        return "admin/product/update.html";
    }

    @PostMapping("/product/update/{id}")
    public String update(@PathVariable Long id, ProductUpdateDto productUpdate){
        productService.updateProduct( id, productUpdate);

        return "redirect:/dashboard/products";
    }

    @GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = productService.deleteProduct(id);
        if (!deleted) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Bu məhsul silinə bilməz, çünki artıq sifariş edilib. Sifariş tarixçəsinin qorunması üçün satılmış məhsullar silinmir.");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "Məhsul uğurla silindi");
        }
        return "redirect:/dashboard/products";
    }
}
