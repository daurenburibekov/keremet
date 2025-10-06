package kz.keremet.market.model.order;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DeliverySlot {
    private LocalDate date;
    private LocalTime fromTime;
    private LocalTime toTime;
}
