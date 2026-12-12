package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.dtos.wishlist.WishlistAddDto;
import az.edu.itbrains.hamnet.dtos.wishlist.WishlistUserDto;

import java.util.List;

public interface WishlistService {
    List<WishlistUserDto> getWishlistItems(String email);
    void createWishlistItem(WishlistAddDto wishlistAddDto, String email);
    void removeItemFromWishlist(Long wishlistId, String email);
}
