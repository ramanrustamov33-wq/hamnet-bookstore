package az.edu.itbrains.hamnet.controllers.admin;

import az.edu.itbrains.hamnet.models.Blog;
import az.edu.itbrains.hamnet.repositories.BlogRepository;
import az.edu.itbrains.hamnet.services.BlogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class BlogController {
    private final BlogService blogService;
    @GetMapping("/blog")
    public String getAll(Model model) {
        model.addAttribute("blogs", blogService.getBlogDashboard());
        return "admin/blog/index";
    }

    @GetMapping("/blog/create")
    public String create() {
        return "admin/blog/create";
    }

    @PostMapping("/blog/create")
    public String create(@ModelAttribute Blog blog) {
        blogService.createBlog(blog);
        return "redirect:/dashboard/blog";
    }

    @GetMapping("/blog/update/{id}")
    public String update(@PathVariable Long id, Model model) {
        model.addAttribute("blog", blogService.getBlogById(id));
        return "admin/blog/update";
    }

    @PostMapping("/blog/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Blog blog) {
        blogService.updateBlog(id, blog);
        return "redirect:/dashboard/blog";
    }

    @GetMapping("/blog/delete/{id}")
    public String delete(@PathVariable Long id) {
        blogService.deleteBlog(id);
        return "redirect:/dashboard/blog";
    }

}
