package kz.keremet.market.model.user;

import jakarta.persistence.*;
import kz.keremet.market.model.common.BaseEntity;
import lombok.*;

@Entity
@Table(name = "business_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BusinessProfile extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "business_account_id", nullable = false, unique = true)
    private BusinessAccount businessAccount;

    private String fullName;
    private String iinBin;
    private String factAddress;
    private String legalAddress;
    private String accountant;
}
