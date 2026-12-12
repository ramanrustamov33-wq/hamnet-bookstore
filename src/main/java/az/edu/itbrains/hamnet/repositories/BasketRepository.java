package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.Basket;
import az.edu.itbrains.hamnet.models.Product;
import az.edu.itbrains.hamnet.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface BasketRepository extends JpaRepository<Basket, Long> {
    Basket findByProductId(Long productId);

    Basket findByProductIdAndUserId(Long productId, Long id);

}
