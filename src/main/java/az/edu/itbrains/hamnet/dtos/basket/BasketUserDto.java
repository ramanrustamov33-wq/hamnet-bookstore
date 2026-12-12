package az.edu.itbrains.hamnet.dtos.basket;

import az.edu.itbrains.hamnet.dtos.product.ProductDto;
import az.edu.itbrains.hamnet.models.Product;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BasketUserDto {
    private Long id;
    private ProductDto product;
    private int quantity;
    private double price;
}
