package az.edu.itbrains.hamnet.dtos.product;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductWishlistDto {
    Long wishlistId;
    Long productId;
    String name;
    String authorName;
    String photoUrl;
    BigDecimal price;
    BigDecimal discount;

}
