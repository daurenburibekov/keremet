package kz.keremet.market.model.order;

import jakarta.persistence.*;
import kz.keremet.market.model.common.BaseEntity;
import kz.keremet.market.model.common.Money;
import kz.keremet.market.model.catalog.Product;
import lombok.*;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private Integer quantity;

    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "unit_price_amount")),
            @AttributeOverride(name = "currency", column = @Column(name = "unit_price_currency"))
    })
    @Embedded
    private Money unitPrice;

    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "line_subtotal_amount")),
            @AttributeOverride(name = "currency", column = @Column(name = "line_subtotal_currency"))
    })
    @Embedded
    private Money lineSubtotal;

    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "line_discount_amount")),
            @AttributeOverride(name = "currency", column = @Column(name = "line_discount_currency"))
    })
    @Embedded
    private Money lineDiscount;

    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "line_total_amount")),
            @AttributeOverride(name = "currency", column = @Column(name = "line_total_currency"))
    })
    @Embedded
    private Money lineTotal;
}
