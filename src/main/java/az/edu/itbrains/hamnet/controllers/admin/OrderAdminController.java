package az.edu.itbrains.hamnet.controllers.admin;

import az.edu.itbrains.hamnet.enums.OrderStatus;
import az.edu.itbrains.hamnet.models.Order;
import az.edu.itbrains.hamnet.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class OrderAdminController {
    private final OrderService orderService;

    @GetMapping("/orders")
    public String getAll(Model model) {
        List<Order> orders = orderService.getAllOrdersForDashboard();
        model.addAttribute("orders", orders);
        model.addAttribute("statuses", List.of(
                OrderStatus.PROCESSING,
                OrderStatus.SHIPPED,
                OrderStatus.DELIVERED
        ));
        return "admin/order/index.html";
    }

    @PostMapping("/order/status/{id}")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam OrderStatus status,
                               RedirectAttributes redirectAttributes) {
        boolean updated = orderService.updateOrderStatus(id, status);
        if (updated) {
            redirectAttributes.addFlashAttribute("successMessage", "Sifariş statusu yeniləndi");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Status yenilənə bilmədi");
        }
        return "redirect:/dashboard/orders";
    }
}
