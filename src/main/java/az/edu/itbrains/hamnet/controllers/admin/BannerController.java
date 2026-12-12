package az.edu.itbrains.hamnet.controllers.admin;

import az.edu.itbrains.hamnet.models.Banner;
import az.edu.itbrains.hamnet.services.BannerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class BannerController {
    private final BannerService bannerService;

    @GetMapping("/banner")
    public String list(Model model) {
        model.addAttribute("banners", bannerService.getAllBanners());
        return "admin/banner/index";
    }


    @GetMapping("/banner/create")
    public String create() {
        return "admin/banner/create";
    }

    @PostMapping("/banner/create")
    public String create(@ModelAttribute Banner banner) {
        bannerService.createBanner(banner);
        return "redirect:/dashboard/banner";
    }

    @GetMapping("/banner/update/{id}")
    public String update(@PathVariable Long id, Model model) {
        model.addAttribute("banner", bannerService.getBannerById(id));
        return "admin/banner/update";
    }

    @PostMapping("/banner/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Banner banner) {
        bannerService.updateBanner(id, banner);
        return "redirect:/dashboard/banner";
    }

    @GetMapping("/banner/delete/{id}")
    public String delete(@PathVariable Long id) {
        bannerService.deleteBanner(id);
        return "redirect:/dashboard/banner";
    }

}
