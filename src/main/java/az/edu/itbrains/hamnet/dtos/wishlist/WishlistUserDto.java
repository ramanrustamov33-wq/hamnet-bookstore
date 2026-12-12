package az.edu.itbrains.hamnet.dtos.wishlist;

import az.edu.itbrains.hamnet.dtos.product.ProductDto;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WishlistUserDto {
    private Long id;
    private ProductDto product;
}
