package kz.keremet.market.model.catalog;

import jakarta.persistence.*;
import kz.keremet.market.model.common.BaseEntity;
import kz.keremet.market.model.pricing.Price;
import lombok.*;
import lombok.experimental.FieldNameConstants;

import java.util.*;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
public class Product extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String unit;
    private String sku;
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false, insertable = false, updatable = false)
    private Category category;

    @Column(name = "category_id", nullable = false)
    private Long categoryId;

    // Базовые цены
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "retail_price_id", insertable = false, updatable = false)
    private Price retailPrice;

    @Column(name = "retail_price_id", nullable = false)
    private Long retailPriceId;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "corporate_price_id", insertable = false, updatable = false)
    private Price corporatePrice;

    @Column(name = "corporate_price_id", nullable = false)
    private Long corporatePriceId;

    private Boolean active = true;
}
