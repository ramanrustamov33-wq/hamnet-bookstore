package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.models.Author;
import az.edu.itbrains.hamnet.models.Product;
import az.edu.itbrains.hamnet.repositories.ProductRepository;
import az.edu.itbrains.hamnet.services.AuthorService;
import az.edu.itbrains.hamnet.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/authors")
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService authorService;
    private final ProductRepository productRepository;

    @GetMapping
    public String listAuthors(Model model) {
        model.addAttribute("groupedAuthors", authorService.getGroupedAuthors());
        return "author/authors";
    }

    @GetMapping("/{authorId}")
    public String authorDetails(@PathVariable Long authorId, Model model) {
        Author author = authorService.getAuthorById(authorId);

        List<Product> products = productRepository.findByAuthor_Id(authorId);

        model.addAttribute("author", author);
        model.addAttribute("products", products);

        return "author/author-detail";
    }
}