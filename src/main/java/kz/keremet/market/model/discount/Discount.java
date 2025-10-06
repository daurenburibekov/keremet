package kz.keremet.market.model.discount;

import jakarta.persistence.*;
import kz.keremet.market.model.common.BaseEntity;
import lombok.*;
import java.time.Instant;
import java.util.*;

@Entity
@Table(name = "discounts")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Discount extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private DiscountType type;

    private Boolean active = true;

    private Instant startsAt;
    private Instant endsAt;

    private Integer minQuantity;
    private Long minSubtotalKzt;
    private String promoCode;

    private Integer maxUses;
    private Integer maxUsesPerUser;

    @OneToMany(mappedBy = "discount", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DiscountTier> tiers = new ArrayList<>();  // для TIERED
}
