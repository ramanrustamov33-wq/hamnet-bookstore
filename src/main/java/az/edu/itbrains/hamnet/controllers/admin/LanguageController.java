package az.edu.itbrains.hamnet.controllers.admin;

import az.edu.itbrains.hamnet.models.Language;
import az.edu.itbrains.hamnet.services.LanguageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class LanguageController {
    private final LanguageService languageService;

    @GetMapping("/languages")
    public String getAll(Model model) {
        List<Language> languages = languageService.getAllLanguages();
        model.addAttribute("languages", languages);
        return "admin/language/index.html";
    }

    @GetMapping("/language/create")
    public String create() {
        return "admin/language/create.html";
    }

    @PostMapping("/language/create")
    public String create(@RequestParam String name) {
        languageService.createLanguage(name);
        return "redirect:/dashboard/languages";
    }

    @GetMapping("/language/update/{id}")
    public String update(@PathVariable Long id, Model model) {
        Language language = languageService.getLanguageById(id);
        model.addAttribute("language", language);
        return "admin/language/update.html";
    }

    @PostMapping("/language/update/{id}")
    public String update(@PathVariable Long id, @RequestParam String name) {
        languageService.updateLanguage(id, name);
        return "redirect:/dashboard/languages";
    }

    @GetMapping("/language/delete/{id}")
    public String delete(@PathVariable Long id) {
        languageService.deleteLanguage(id);
        return "redirect:/dashboard/languages";
    }
}
