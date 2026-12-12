package az.edu.itbrains.hamnet.controllers.admin;

import az.edu.itbrains.hamnet.dtos.author.AuthorCreateDto;
import az.edu.itbrains.hamnet.dtos.author.AuthorUpdateDto;
import az.edu.itbrains.hamnet.models.Author;
import az.edu.itbrains.hamnet.services.AuthorService;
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
public class AuthorAdminController {
    private final AuthorService authorService;

    @GetMapping("/authors")
    public String getAll(Model model) {
        List<Author> authors = authorService.getAllAuthorsForDashboard();
        model.addAttribute("authors", authors);
        return "admin/author/index.html";
    }

    @GetMapping("/author/create")
    public String create() {
        return "admin/author/create.html";
    }

    @PostMapping("/author/create")
    public String create(AuthorCreateDto authorCreate) {
        authorService.createAuthor(authorCreate);
        return "redirect:/dashboard/authors";
    }

    @GetMapping("/author/update/{id}")
    public String update(@PathVariable Long id, Model model) {
        Author author = authorService.getAuthorById(id);
        model.addAttribute("author", author);
        return "admin/author/update.html";
    }

    @PostMapping("/author/update/{id}")
    public String update(@PathVariable Long id, AuthorUpdateDto authorUpdate) {
        authorService.updateAuthor(id, authorUpdate);
        return "redirect:/dashboard/authors";
    }

    @GetMapping("/author/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = authorService.deleteAuthor(id);
        if (!deleted) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Bu müəllif silinə bilməz, çünki onun adına kitablar mövcuddur. Əvvəlcə kitabları silin və ya başqa müəllifə keçirin.");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "Müəllif uğurla silindi");
        }
        return "redirect:/dashboard/authors";
    }
}
