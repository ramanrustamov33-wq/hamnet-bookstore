package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.Order;
import az.edu.itbrains.hamnet.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findAllByUserOrderByPurchaseDateDesc(User user);
    List<Order> findAllByOrderByPurchaseDateDesc();

}
