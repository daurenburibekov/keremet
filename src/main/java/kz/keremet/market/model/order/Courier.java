package kz.keremet.market.model.order;

import jakarta.persistence.*;
import kz.keremet.market.model.common.BaseEntity;
import lombok.*;

@Entity
@Table(name = "couriers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Courier extends BaseEntity {
    private String name;
    private String phone;
    private String vehicle;
    private Boolean active = true;
}
