package kz.keremet.market.dto.catalog;

import kz.keremet.market.dto.BaseEntityDto;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto extends BaseEntityDto {

    private String name;

    private String unit;
    private String sku;
    private String description;

    private Long categoryId;
    private Long retailPriceId;
    private Long corporatePriceId;

    private Boolean active = true;
}
