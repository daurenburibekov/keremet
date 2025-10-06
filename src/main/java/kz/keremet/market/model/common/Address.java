package kz.keremet.market.model.common;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Address {
    private String country;
    private String city;
    private String street;
    private String house;
    private String apartmentOrOffice;
    private String comment;
    private String phone;
    private Boolean isDefault;
}
