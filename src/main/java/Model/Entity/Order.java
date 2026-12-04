package Model.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    // Mã đơn hàng tự sinh UUID
    @Column(nullable = false, unique = true, length = 100)
    private String serialNumber = UUID.randomUUID().toString();


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;


    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.WAITING;


    @Column(length = 100)
    private String note;


    @Column(length = 100)
    private String receiveName;

    @Column(length = 255)
    private String receiveAddress;

    @Column(length = 15)
    private String receivePhone;


    private LocalDate createdAt = LocalDate.now();

    // Ngày giao hàng dự kiến
    private LocalDate receivedAt = LocalDate.now().plusDays(4);

}
