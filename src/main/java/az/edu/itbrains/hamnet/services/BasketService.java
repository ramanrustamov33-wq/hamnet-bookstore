package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.dtos.basket.BasketAddDto;
import az.edu.itbrains.hamnet.dtos.basket.BasketUserDto;

import java.util.List;

public interface BasketService {
    List<BasketUserDto> getBasketItems(String email);

    void createBasketItem(BasketAddDto basketAddDto, String email);
    void updateBasketItemQuantity(Long productId, int quantity, String email);
    void removeItemFromBasket(Long basketId, String email);
    void removeUserBasketItems(String email);

    }
