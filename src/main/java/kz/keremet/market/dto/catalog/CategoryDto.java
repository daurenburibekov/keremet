package kz.keremet.market.dto.catalog;

import kz.keremet.market.dto.BaseEntityDto;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto extends BaseEntityDto {

    private String name;
    private String slug;
    private Integer sort;
}
