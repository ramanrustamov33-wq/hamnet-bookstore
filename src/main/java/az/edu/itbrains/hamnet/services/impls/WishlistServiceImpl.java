package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.dtos.wishlist.WishlistAddDto;
import az.edu.itbrains.hamnet.dtos.wishlist.WishlistUserDto;
import az.edu.itbrains.hamnet.models.Product;
import az.edu.itbrains.hamnet.models.User;
import az.edu.itbrains.hamnet.models.Wishlist;
import az.edu.itbrains.hamnet.repositories.WishlistRepository;
import az.edu.itbrains.hamnet.services.ProductService;
import az.edu.itbrains.hamnet.services.UserService;
import az.edu.itbrains.hamnet.services.WishlistService;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService {
    private final WishlistRepository wishlistRepository;
    private final ProductService productService;
    private final UserService userService;
    private final ModelMapper modelMapper;


    @Override
    public void createWishlistItem(WishlistAddDto dto, String email) {
        Product product = productService.getProductById(dto.getProductId());
        User user = userService.getUserByEmail(email);

        Wishlist existing = wishlistRepository.findByProductIdAndUserId(product.getId(), user.getId());
        if (existing == null) {
            Wishlist item = new Wishlist();
            item.setUser(user);
            item.setProduct(product);
            wishlistRepository.save(item);
        }
    }

    @Override
    public List<WishlistUserDto> getWishlistItems(String email) {
        User user = userService.getUserByEmail(email);
        List<Wishlist> wishlist = user.getWishlist();

        return wishlist.stream().map(item -> {
            WishlistUserDto dto = modelMapper.map(item, WishlistUserDto.class);
            Product product = item.getProduct();

            if (product != null && product.getPhotos() != null && !product.getPhotos().isEmpty()) {
                dto.getProduct().setPhotoUrl(product.getPhotos().get(0).getUrl());
            } else {
                dto.getProduct().setPhotoUrl("/images/default-book.png");
            }
            return dto;
        }).toList();
    }

    @Override
    public void removeItemFromWishlist(Long wishlistId, String email) {
        Wishlist item = wishlistRepository.findById(wishlistId)
                .orElseThrow(() -> new RuntimeException("Məhsul tapılmadı"));

        if (item.getUser().getEmail().equals(email)) {
            wishlistRepository.delete(item);
        } else {
            throw new RuntimeException("İcazəsiz əməliyyat!");
        }
    }


}
