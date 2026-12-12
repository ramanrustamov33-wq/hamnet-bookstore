package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.services.AboutService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class AboutPageController {
    private final AboutService aboutService;

    @GetMapping("/about")
    public String about(Model model) {
        var aboutList = aboutService.getAboutDashboard();
        model.addAttribute("about", aboutList.isEmpty() ? null : aboutList.get(0));

        return "about/about";
    }

}
