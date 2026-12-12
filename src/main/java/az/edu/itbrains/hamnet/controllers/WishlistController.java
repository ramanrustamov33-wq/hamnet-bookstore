package az.edu.itbrains.hamnet.controllers;

import az.edu.itbrains.hamnet.dtos.wishlist.WishlistAddDto;
import az.edu.itbrains.hamnet.dtos.wishlist.WishlistUserDto;

import az.edu.itbrains.hamnet.services.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    @GetMapping("/wishlist")
    @PreAuthorize("isAuthenticated()")
    public String wishlist(Model model, Principal principal) {
        String email = principal.getName();
        List<WishlistUserDto> wishlistItems = wishlistService.getWishlistItems(email);
        model.addAttribute("wishlistItems", wishlistItems);
        return "wishlist/wishlist";
    }

    @PostMapping("/addToWishlist")
    @PreAuthorize("isAuthenticated()")
    public String addToWishlist(WishlistAddDto wishlistAddDto, Principal principal) {
        String email = principal.getName();
        wishlistService.createWishlistItem(wishlistAddDto, email);
        return "redirect:/wishlist";
    }

    @PostMapping("/wishlist/remove")
    @PreAuthorize("isAuthenticated()")
    public String removeItem(@RequestParam Long wishlistId, Principal principal) {
        wishlistService.removeItemFromWishlist(wishlistId, principal.getName());
        return "redirect:/wishlist";
    }
}