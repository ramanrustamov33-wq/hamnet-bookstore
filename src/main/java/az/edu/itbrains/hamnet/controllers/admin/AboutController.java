package az.edu.itbrains.hamnet.controllers.admin;

import az.edu.itbrains.hamnet.models.About;
import az.edu.itbrains.hamnet.services.AboutService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class AboutController {

    private final AboutService aboutService;

    @GetMapping("/about")
    public String getAll(Model model) {
        model.addAttribute("abouts", aboutService.getAboutDashboard());
        return "admin/about/index";
    }

    @GetMapping("/about/create")
    public String create() { return "admin/about/create"; }

    @PostMapping("/about/create")
    public String create(@ModelAttribute About about) {
        aboutService.createAbout(about);
        return "redirect:/dashboard/about";
    }

    @GetMapping("/about/update/{id}")
    public String update(@PathVariable Long id, Model model) {
        model.addAttribute("about", aboutService.getAboutById(id));
        return "admin/about/update";
    }

    @PostMapping("/about/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute About about) {
        aboutService.updateAbout(id, about);
        return "redirect:/dashboard/about";
    }

    @GetMapping("/about/delete/{id}")
    public String delete(@PathVariable Long id) {
        aboutService.deleteAbout(id);
        return "redirect:/dashboard/about";
    }
}