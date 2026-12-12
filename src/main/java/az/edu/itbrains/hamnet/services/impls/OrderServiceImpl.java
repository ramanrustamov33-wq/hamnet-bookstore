package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.dtos.email.OrderEmailItemDto;
import az.edu.itbrains.hamnet.enums.OrderStatus;
import az.edu.itbrains.hamnet.models.Basket;
import az.edu.itbrains.hamnet.models.Order;
import az.edu.itbrains.hamnet.models.Product;
import az.edu.itbrains.hamnet.models.User;
import az.edu.itbrains.hamnet.repositories.OrderRepository;
import az.edu.itbrains.hamnet.repositories.ProductRepository;
import az.edu.itbrains.hamnet.services.BasketService;
import az.edu.itbrains.hamnet.services.EmailService;
import az.edu.itbrains.hamnet.services.OrderService;
import az.edu.itbrains.hamnet.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserService userService;
    private final BasketService basketService;
    private final ProductRepository productRepository;
    private final EmailService emailService;

    @Override
    public boolean createOrder(String email, String cardLastFour) {
        User findUser = userService.getUserByEmail(email);

        if (findUser.getBasket() == null || findUser.getBasket().isEmpty()) {
            return false;
        }

        for (Basket basketItem : findUser.getBasket()) {
            Product product = basketItem.getProduct();
            if (product.getQuantity() < basketItem.getQuantity()) {
                return false;
            }
        }

        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Basket basketItem : findUser.getBasket()) {
            BigDecimal discount = basketItem.getProduct().getDiscount();
            BigDecimal unitPrice = (discount != null && discount.compareTo(BigDecimal.ZERO) > 0)
                    ? discount : basketItem.getProduct().getPrice();
            totalPrice = totalPrice.add(unitPrice.multiply(BigDecimal.valueOf(basketItem.getQuantity())));
        }

        BigDecimal deliveryPrice = (totalPrice.compareTo(BigDecimal.ZERO) > 0
                && totalPrice.compareTo(BigDecimal.valueOf(30)) < 0)
                ? BigDecimal.valueOf(4) : BigDecimal.ZERO;

        List<OrderEmailItemDto> emailItems = new ArrayList<>();

        for (Basket basketItem : findUser.getBasket()) {
            Order order = new Order();
            order.setUser(findUser);
            order.setProduct(basketItem.getProduct());
            order.setQuantity(basketItem.getQuantity());

            order.setFrozenProductName(basketItem.getProduct().getName());

            BigDecimal discount = basketItem.getProduct().getDiscount();
            BigDecimal unitPrice = (discount != null && discount.compareTo(BigDecimal.ZERO) > 0)
                    ? discount : basketItem.getProduct().getPrice();

            BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(basketItem.getQuantity()));

            order.setFrozenPrice(unitPrice);
            order.setPrice(lineTotal);
            order.setDeliveryPrice(deliveryPrice);
            order.setPurchaseDate(new Date());
            order.setStatus(OrderStatus.PROCESSING);

            orderRepository.save(order);

            Product product = basketItem.getProduct();
            product.setSoldCount(product.getSoldCount() + basketItem.getQuantity());
            product.setQuantity(product.getQuantity() - basketItem.getQuantity());

            if (product.getQuantity() <= 0) {
                product.setQuantity(0);
                product.setAvailable(false);
            }

            productRepository.save(product);

            String photoUrl = (product.getPhotos() != null && !product.getPhotos().isEmpty())
                    ? product.getPhotos().get(0).getUrl()
                    : "https://via.placeholder.com/50";

            emailItems.add(new OrderEmailItemDto(product.getName(), basketItem.getQuantity(), photoUrl));
        }

        BigDecimal finalTotal = totalPrice.add(deliveryPrice);

        basketService.removeUserBasketItems(email);

        String customerName = (findUser.getFirstname() != null ? findUser.getFirstname() : "")
                + " "
                + (findUser.getLastname() != null ? findUser.getLastname() : "");
        customerName = customerName.trim();
        if (customerName.isEmpty()) {
            customerName = findUser.getEmail();
        }

        emailService.sendOrderConfirmationEmail(findUser.getEmail(), customerName, emailItems, finalTotal);

        return true;
    }



    @Override
    public List<Order> getAllOrdersForDashboard() {
        return orderRepository.findAllByOrderByPurchaseDateDesc();
    }

    @Override
    public boolean updateOrderStatus(Long orderId, OrderStatus status) {
        try {
            Order order = orderRepository.findById(orderId).orElseThrow();
            order.setStatus(status);
            orderRepository.save(order);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}