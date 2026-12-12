package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WishlistRepository  extends JpaRepository<Wishlist,Long> {
    Wishlist findByProductIdAndUserId(Long productId, Long userId);
}
