package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.dtos.basket.BasketAddDto;
import az.edu.itbrains.hamnet.dtos.basket.BasketUserDto;
import az.edu.itbrains.hamnet.services.BasketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class BasketController {

    private final BasketService basketService;


    @GetMapping("/basket")
    @PreAuthorize("isAuthenticated()")
    public String basket(Model model, Principal principal) {
        String email = principal.getName();
        List<BasketUserDto> basketItems = basketService.getBasketItems(email);

        double totalPrice = basketItems.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();

        double deliveryPrice = (totalPrice > 0 && totalPrice < 30) ? 4.0 : 0.0;
        double finalTotal = totalPrice + deliveryPrice;

        model.addAttribute("baskets", basketItems);
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("deliveryPrice", deliveryPrice);
        model.addAttribute("finalTotal", finalTotal);

        return "basket/basket";
    }
    @PostMapping("/addToCart")
    @PreAuthorize("isAuthenticated()")
    public String addToCart(BasketAddDto basketAddDto, Principal principal){
        String email = principal.getName();
        basketService.createBasketItem(basketAddDto, email);
        return "redirect:/basket";
    }

    @PostMapping("/basket/update")
    @ResponseBody
    public ResponseEntity<String> updateBasketQuantity(@RequestParam Long productId,
                                                       @RequestParam int quantity, Principal principal) {
        String email = principal.getName();
        basketService.updateBasketItemQuantity(productId, quantity, email);
        return ResponseEntity.ok("Uğurla yeniləndi");
    }
    @PostMapping("/basket/remove")
    @PreAuthorize("isAuthenticated()")
    public String removeItem(Long basketId, Principal principal) {
        basketService.removeItemFromBasket(basketId, principal.getName());
        return "redirect:/basket";
    }
}
