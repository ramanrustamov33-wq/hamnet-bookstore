package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.dtos.basket.BasketAddDto;
import az.edu.itbrains.hamnet.dtos.basket.BasketUserDto;
import az.edu.itbrains.hamnet.dtos.product.ProductDto;
import az.edu.itbrains.hamnet.models.Basket;
import az.edu.itbrains.hamnet.models.Product;
import az.edu.itbrains.hamnet.models.User;
import az.edu.itbrains.hamnet.repositories.BasketRepository;
import az.edu.itbrains.hamnet.repositories.ProductRepository;
import az.edu.itbrains.hamnet.repositories.UserRepository;
import az.edu.itbrains.hamnet.services.BasketService;
import az.edu.itbrains.hamnet.services.ProductService;
import az.edu.itbrains.hamnet.services.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BasketServiceImpl implements BasketService {

    private final BasketRepository basketRepository;
    private final ProductService productService;
    private final UserService userService;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;


    @Override
    public void createBasketItem(BasketAddDto basketAddDto, String email) {
        Product product = productService.getProductById(basketAddDto.getProductId());
        User user = userService.getUserByEmail(email);

        Basket existingBasketItem = basketRepository.findByProductIdAndUserId(product.getId(), user.getId());

        if (existingBasketItem == null) {
            Basket basketItem = new Basket();
            basketItem.setUser(user);
            basketItem.setProduct(product);
            basketItem.setQuantity(basketAddDto.getQuantity());
            basketRepository.save(basketItem);
        } else {
            existingBasketItem.setQuantity(existingBasketItem.getQuantity() + basketAddDto.getQuantity());
            basketRepository.save(existingBasketItem);
        }
    }

    @Override
    public List<BasketUserDto> getBasketItems(String email) {
        User user = userService.getUserByEmail(email);
        List<Basket> basketList = user.getBasket();

        if (basketList == null || basketList.isEmpty()) {
            return List.of();
        }

        return basketList.stream().map(basket -> {
            BasketUserDto dto = modelMapper.map(basket, BasketUserDto.class);

            Product product = basket.getProduct();

            if (product != null) {
                BigDecimal price = product.getPrice() != null ? product.getPrice() : BigDecimal.ZERO;
                BigDecimal discount = product.getDiscount() != null ? product.getDiscount() : BigDecimal.ZERO;

                BigDecimal finalPrice = discount.compareTo(BigDecimal.ZERO) > 0 ? discount : price;

                dto.setPrice(finalPrice.doubleValue());

                if (product.getPhotos() != null && !product.getPhotos().isEmpty()) {
                    dto.getProduct().setPhotoUrl(product.getPhotos().get(0).getUrl());
                } else {
                    dto.getProduct().setPhotoUrl("/images/default-book.png");
                }
            } else {
                dto.getProduct().setPhotoUrl("/images/default-book.png");
            }

            return dto;
        }).toList();
    }

    @Override
    public void updateBasketItemQuantity(Long productId, int quantity, String email) {
        User user = userRepository.findByEmail(email);
        Basket basket = basketRepository.findByProductIdAndUserId(productId, user.getId());

        if (basket != null) {
            basket.setQuantity(quantity);
            basketRepository.save(basket);
        }
    }

    @Override
    public void removeItemFromBasket(Long basketId, String email) {
        Basket basket = basketRepository.findById(basketId)
                .orElseThrow(() -> new RuntimeException("Məhsul tapılmadı"));


        if (basket.getUser().getEmail().equals(email)) {
            basketRepository.delete(basket);
        } else {
            throw new RuntimeException("İcazəsiz əməliyyat!");
        }
    }



    @Override
    public void removeUserBasketItems(String email) {
        User user = userService.getUserByEmail(email);
        List<Basket> baskets = user.getBasket();
        basketRepository.deleteAll(baskets);
    }
}