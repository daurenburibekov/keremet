package kz.keremet.market.model.user;

import jakarta.persistence.*;
import kz.keremet.market.model.common.BaseEntity;
import kz.keremet.market.model.common.Address;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "business_accounts")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BusinessAccount extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String email;
    private String phone;

    private boolean corporate;
    private boolean noBonus;

    @OneToOne(mappedBy = "businessAccount", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private BusinessProfile profile;

    @OneToMany(mappedBy = "businessAccount", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Division> divisions = new ArrayList<>();
}
