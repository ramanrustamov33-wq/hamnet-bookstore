package az.edu.itbrains.hamnet.models;

import az.edu.itbrains.hamnet.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Product product;

    @Column(name="price", precision=10, scale=2)
    private BigDecimal price;

    @ManyToOne
    private User user;

    private Date purchaseDate;

    private String frozenProductName;
    private BigDecimal frozenPrice;

    private int quantity;

    @Column(precision = 10, scale = 2)
    private BigDecimal deliveryPrice;

    @Column(name = "card_last_four", length = 4)
    private String cardLastFour;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private OrderStatus status = OrderStatus.PROCESSING;
}
