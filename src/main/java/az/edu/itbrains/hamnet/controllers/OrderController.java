package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.dtos.basket.BasketUserDto;
import az.edu.itbrains.hamnet.models.Order;
import az.edu.itbrains.hamnet.models.User;
import az.edu.itbrains.hamnet.repositories.OrderRepository;
import az.edu.itbrains.hamnet.services.OrderService;
import az.edu.itbrains.hamnet.services.UserService;
import az.edu.itbrains.hamnet.services.BasketService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    private final OrderRepository orderRepository;
    private final UserService userService;
    private final BasketService basketService;

    @GetMapping("/order/confirm")
    @PreAuthorize("isAuthenticated()")
    public String confirmOrderPage(Model model, Principal principal, RedirectAttributes redirectAttributes) {
        String email = principal.getName();
        List<BasketUserDto> basketItems = basketService.getBasketItems(email);

        if (basketItems.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Səbətiniz boşdur.");
            return "redirect:/basket";
        }

        double totalPrice = basketItems.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
        double deliveryPrice = (totalPrice > 0 && totalPrice < 30) ? 4.0 : 0.0;
        double finalTotal = totalPrice + deliveryPrice;

        model.addAttribute("baskets", basketItems);
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("deliveryPrice", deliveryPrice);
        model.addAttribute("finalTotal", finalTotal);

        return "order/order-confirm";
    }

    @PostMapping("/order")
    @PreAuthorize("isAuthenticated()")
    public String order(@RequestParam("cardNumber") String cardNumber,
                        Principal principal,
                        RedirectAttributes redirectAttributes) {

        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            redirectAttributes.addFlashAttribute("errorMessage", "Kart nömrəsi 16 rəqəmdən ibarət olmalıdır.");
            return "redirect:/order/confirm";
        }

        String lastFour = cardNumber.substring(cardNumber.length() - 4);
        String email = principal.getName();

        boolean isCreated = orderService.createOrder(email, lastFour);

        if (isCreated) {
            redirectAttributes.addFlashAttribute("successMessage", "Sifarişiniz uğurla yerinə yetirildi!");
            return "redirect:/orders";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Səbətiniz boş olduğu üçün sifariş yaradıla bilmədi.");
            return "redirect:/basket";
        }
    }

    @GetMapping("/orders")
    @PreAuthorize("isAuthenticated()")
    public String getOrders(Model model, Principal principal) {
        String email = principal.getName();
        User user = userService.getUserByEmail(email);

        List<Order> orders = orderRepository.findAllByUserOrderByPurchaseDateDesc(user);

        model.addAttribute("orders", orders);
        return "order/order";
    }
}
