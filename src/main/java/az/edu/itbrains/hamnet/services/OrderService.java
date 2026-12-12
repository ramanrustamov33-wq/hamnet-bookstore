package az.edu.itbrains.hamnet.services;

import az.edu.itbrains.hamnet.enums.OrderStatus;
import az.edu.itbrains.hamnet.models.Order;

import java.util.List;

public interface OrderService {
    boolean createOrder(String email, String cardLastFour);
    List<Order> getAllOrdersForDashboard();
    boolean updateOrderStatus(Long orderId, OrderStatus status);
}
