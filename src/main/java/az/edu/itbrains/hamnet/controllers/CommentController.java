package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.models.Comment;
import az.edu.itbrains.hamnet.models.Product;
import az.edu.itbrains.hamnet.models.User;
import az.edu.itbrains.hamnet.repositories.CommentRepository;
import az.edu.itbrains.hamnet.repositories.UserRepository;
import az.edu.itbrains.hamnet.services.CommentService;
import az.edu.itbrains.hamnet.services.CommentService;
import az.edu.itbrains.hamnet.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;
    private final ProductService productService;
    private final CommentRepository commentRepository;

    @PostMapping("/comment/add")
    @PreAuthorize("isAuthenticated()")
    public String addComment(@RequestParam Long productId,
                             @RequestParam String comment,
                             @RequestParam int rating,
                             @RequestParam String displayName,
                             Principal principal) {

        String email = (principal != null) ? principal.getName() : null;

        commentService.addComment(productId, email, comment, rating, displayName);

        Product product = productService.getProductById(productId);

        return "redirect:/" + product.getCategory().getSlug() + "/" + product.getSlug();
    }

    @GetMapping("/comment/delete/{id}")
    @PreAuthorize("isAuthenticated()")
    public String deleteComment(@PathVariable Long id,
                                Principal principal,
                                RedirectAttributes redirectAttributes) {

        Comment comment = commentRepository.findById(id).orElse(null);
        if (comment == null) {
            return "redirect:/";
        }

        Product product = comment.getProduct();
        String email = (principal != null) ? principal.getName() : null;

        boolean deleted = commentService.deleteComment(id, email);
        if (!deleted) {
            redirectAttributes.addFlashAttribute("errorMessage", "Bu şərhi silmək icazəniz yoxdur");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "Şərh silindi");
        }

        return "redirect:/" + product.getCategory().getSlug() + "/" + product.getSlug();
    }
}
