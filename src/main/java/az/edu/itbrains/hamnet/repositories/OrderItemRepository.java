package az.edu.itbrains.hamnet.repositories;

import az.edu.itbrains.hamnet.models.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {
}
