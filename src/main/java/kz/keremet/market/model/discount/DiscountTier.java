package kz.keremet.market.model.discount;

import jakarta.persistence.*;
import kz.keremet.market.model.common.BaseEntity;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "discount_tiers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DiscountTier extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "discount_id", nullable = false)
    private Discount discount;

    private Integer fromQuantity;
    private Integer toQuantity;

    private BigDecimal percentOff;
    private Long fixedOffKzt;
}
