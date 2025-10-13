package kz.keremet.market.model.order;

import jakarta.persistence.*;
import kz.keremet.market.model.common.BaseEntity;
import kz.keremet.market.model.common.Address;
import kz.keremet.market.model.common.Money;
import kz.keremet.market.model.user.User;
import kz.keremet.market.model.user.Division;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "division_id")
    private Division division;

    @Embedded
    private Address deliveryAddress;

    @Embedded
    private DeliverySlot deliverySlot;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "subtotal_amount")),
            @AttributeOverride(name = "currency", column = @Column(name = "subtotal_currency"))
    })
    @Embedded
    private Money subtotal;

    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "discount_amount")),
            @AttributeOverride(name = "currency", column = @Column(name = "discount_currency"))
    })
    @Embedded
    private Money discountTotal;

    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "delivery_amount")),
            @AttributeOverride(name = "currency", column = @Column(name = "delivery_currency"))
    })
    @Embedded
    private Money deliveryFee;

    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "total_amount")),
            @AttributeOverride(name = "currency", column = @Column(name = "total_currency"))
    })
    @Embedded
    private Money total;

    private String comments;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courier_id")
    private Courier courier;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();
}
