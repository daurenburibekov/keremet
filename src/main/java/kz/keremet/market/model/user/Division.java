package kz.keremet.market.model.user;

import jakarta.persistence.*;
import kz.keremet.market.model.common.BaseEntity;
import kz.keremet.market.model.order.Courier;
import lombok.*;

@Entity
@Table(name = "divisions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Division extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "business_account_id", nullable = false)
    private BusinessAccount businessAccount;

    @Column(nullable = false)
    private String name;

    private String address;
    private Integer sort;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courier_id")
    private Courier courier;
}
