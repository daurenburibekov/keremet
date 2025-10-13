package kz.keremet.market.model.pricing;

import jakarta.persistence.*;
import kz.keremet.market.model.common.Money;
import lombok.*;

@Entity
@Table(name = "prices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Price {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PriceType type;

    @Embedded
    private Money money;
}
