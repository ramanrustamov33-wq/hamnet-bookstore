package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.models.Blog;
import az.edu.itbrains.hamnet.services.BlogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class BlogPublicController {
    private final BlogService blogService;

    @GetMapping("/blog/{slug}")
    public String detail(@PathVariable String slug, Model model) {
        Blog blog = blogService.getBlogBySlug(slug);
        if (blog == null) {
            return "redirect:/";
        }
        model.addAttribute("blog", blog);
        return "blog/blog-detail";
    }
}
