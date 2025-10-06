package kz.keremet.market.model.catalog;

import jakarta.persistence.*;
import kz.keremet.market.model.common.BaseEntity;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "categories")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Category extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;

    private String slug;
    private Integer sort;

    @OneToMany(mappedBy = "category")
    private List<Product> products = new ArrayList<>();
}
