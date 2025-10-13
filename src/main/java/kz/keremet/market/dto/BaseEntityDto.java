package kz.keremet.market.dto;

import lombok.*;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaseEntityDto {
    private Long id;
    private Instant createdAt;
    private Instant updatedAt;
}
